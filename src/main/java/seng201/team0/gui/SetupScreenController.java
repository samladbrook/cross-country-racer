package seng201.team0.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import seng201.team0.GameEngine;
import seng201.team0.models.Car;
import seng201.team0.models.Difficulty;
import seng201.team0.services.CarService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SetupScreenController extends ScreenController {
    public SetupScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/SetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Car Manager Setup";
    }

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private TextField nameTextField;

    @FXML
    private Label balanceLabel;

    @FXML
    private Button car1Button;

    @FXML
    private Button car2Button;

    @FXML
    private Button car3Button;

    @FXML
    private Button car4Button;

    @FXML
    private Button car5Button;

    @FXML
    private Button car6Button;

    @FXML
    private Button selectedCar1Button;

    @FXML
    private Button selectedCar2Button;

    @FXML
    private Button selectedCar3Button;

    @FXML
    private Slider seasonLengthSlider;

    @FXML
    private RadioButton rookieRadioButton;

    @FXML
    private RadioButton proRadioButton;

    @FXML
    private Label speedLabel;

    @FXML
    private Label handlingLabel;

    @FXML
    private Label reliabilityLabel;

    @FXML
    private Label fuelLabel;

    @FXML
    private Label costLabel;

    @FXML
    private Label descriptionLabel;

    @FXML
    private Label statisticsLabel;

    @FXML
    private Label errorMessageLabel;

    @FXML
    private ToggleGroup difficultyGroup;

    @FXML
    public void onContinueClicked() {
        if (checkValidInputs()) {
            ArrayList<Car> cleanCarsList = cleanSelectedCarsList(this.selectedCars);
            getGameEngine().startNewGame(this.nameTextField.getText(), this.balance, cleanCarsList, this.selectedDifficulty);
        }
    }

    @FXML
    public void onClearCarsClicked() {
        if (selectedDifficulty != null) {
            removeSelectedCars();

            this.balance = getSelectedDifficulty().getStartingBalance();
            updateBalanceLabel();

            initialize();
        }


    }

    private Difficulty selectedDifficulty;
    private int selectedCarIndex;
    private final Car[] selectedCars = new Car[3];
    private int balance;
    private List<Car> defaultCarList;

    public Difficulty getSelectedDifficulty() {
        return selectedDifficulty;
    }

    public void initialize() {
//        So cursor doesn't immediately go to the name text field
        Platform.runLater(() -> anchorPane.requestFocus());

        this.selectedCarIndex = -1;

        List<Button> selectedCarButtons = List.of(selectedCar1Button, selectedCar2Button, selectedCar3Button);

        this.defaultCarList = getGameEngine().getCarService().getDefaultCarsList();

        carButtonInitializer();

        for (int i = 0; i < selectedCarButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
            selectedCarButtons.get(i).setText("Car " + (i+1));
            selectedCarButtons.get(i).setOnAction(event ->
                    onSelectedCarButtonClicked(selectedCarButtons, buttonIndex));
        }

        difficultyGroup = new ToggleGroup();
        rookieRadioButton.setToggleGroup(difficultyGroup);
        proRadioButton.setToggleGroup(difficultyGroup);
        errorMessageLabel.setText("");

        seasonLengthSlider.valueProperty().addListener((observable, oldValue, newValue) ->
                getGameEngine().setSeasonLength(newValue.intValue()));

    }

    public void carButtonInitializer() {
        List<Button> carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);
        for (int i = 0; i < carButtons.size(); i++) {
            int carButtonIndex = i;
            Button carButton = carButtons.get(i);
            carButton.setOnAction(event -> onCarButtonClicked(carButtonIndex));
            carButton.setText(String.valueOf(defaultCarList.get(i).getName()));
            carButton.setDisable(false);
            if (defaultCarList.get(i).getCost() > balance && checkDifficultySet()) {
                carButton.setDisable(true);
            }
        }
    }

    public void onCarButtonClicked(int carIndex) {
        updateStats(getGameEngine().getCarService().getDefaultCarsList().get(carIndex));
            this.selectedCarIndex = carIndex;
    }

    public void removeSelectedCars() {
        Arrays.fill(selectedCars, null);
    }

    public void updateStats(Car car) {
        this.statisticsLabel.setText(car.getName() + " Statistics:");
        this.speedLabel.setText("Speed: " + car.getAdjustedSpeed() + "kph");
        this.handlingLabel.setText("Handling: " + car.getCurrentHandling().getQualityMeasure());
        this.reliabilityLabel.setText("Reliability: " + car.getCurrentReliability().getQualityMeasure()*100/8 + "%");
        this.fuelLabel.setText("Fuel range: " + car.getRange() + "km");
        this.costLabel.setText("Cost: $" + car.getCost());
        this.descriptionLabel.setText("Description: " + car.getDescription());
    }

    public void onSelectedCarButtonClicked(List<Button> selectedCarButtons, int CarIndex) {
        CarService carService = getGameEngine().getCarService();
        if (selectedCarIndex != -1) {
            Car selectedCar = carService.getDefaultCarsList().get(selectedCarIndex);
            // Only add the selected rocket to the array of selected rockets if it isn't already in
            // the array.
            if (Arrays.stream(selectedCars).noneMatch(car -> car == selectedCar) && checkDifficultySet()) {
                selectedCarButtons.get(CarIndex).setText(selectedCar.getName());
                selectedCars[CarIndex] = selectedCar;
                updateBalance(-selectedCar.getCost());
                carButtonInitializer();
                errorMessageLabel.setText("");
            } else if (!checkDifficultySet()) {
                errorMessageLabel.setText("Select difficulty first");
            } else {
                errorMessageLabel.setText(selectedCar.getName() + " is all ready selected");
            }
        }
        selectedCarIndex = -1;
    }

    public void onRookieClicked() {
        setDifficulty(Difficulty.ROOKIE);
    }

    public void onProClicked() {
        setDifficulty(Difficulty.PRO);
    }

    public void setDifficulty(Difficulty difficulty) {
        if (this.selectedDifficulty != null) {
            removeSelectedCars();
        }

        this.selectedDifficulty = difficulty;
        this.balance = difficulty.getStartingBalance();
        updateBalanceLabel();

        initialize();
    }

    public void updateBalance(int value) {
        this.balance += value;
        updateBalanceLabel();
    }

    public void updateBalanceLabel() {
        balanceLabel.setText("Balance: $" + this.balance);
    }

    public boolean checkValidInputs() {
        if (!checkValidName()) {
            errorMessageLabel.setText("Invalid Name!");
            return false;
        } else if (!checkDifficultySet()) {
            errorMessageLabel.setText("Select a Difficulty!");
            return false;
        } else if (!checkValidCars()) {
            errorMessageLabel.setText("Select at Least 1 Car!");
            return false;
        }
        return true;

    }

    public boolean checkValidName() {
        String nameString = this.nameTextField.getText();
        int nameCharacters = nameString.length();
        return nameCharacters >= 3 && nameCharacters <= 15 && !containsSpecialCharacters(nameString);
    }

    public boolean containsSpecialCharacters(String string) {
        return string.matches(".*[^a-zA-Z0-9 ].*");
    }

    public boolean checkValidCars() {
        int nullCount = 0;
        for (Car car :selectedCars) {
            if (car == null) {
                nullCount += 1;
            }
        }
        return nullCount < 3;
    }

    public boolean checkDifficultySet() {
        return this.selectedDifficulty != null;
    }

    public ArrayList<Car> cleanSelectedCarsList(Car[] selectedCars) {
        ArrayList<Car> cleanCarsList = new ArrayList<>();
        for (Car car : selectedCars) {
            if (car != null) {
                cleanCarsList.add(car);
            }
        }
        return cleanCarsList;
    }
}