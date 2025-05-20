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
    private Label statisticsLabel;

    @FXML
    private Label errorMessageLabel;

    @FXML
    private ToggleGroup difficultyGroup;

    @FXML
    public void onContinueClicked() {
        if (checkValidInputs()) {
            ArrayList<Car> cleanCarsList = cleanSelectedCarsList(this.selectedCars);
            getGameEngine().startNewGame(this.nameTextField.getText(), 100, cleanCarsList, this.selectedDifficulty);
        }
    }

    private Difficulty selectedDifficulty;
    private int selectedCarIndex = -1;
    private final Car[] selectedCars = new Car[3];
    private int balance;


    public void initialize() {
//        So cursor doesn't immediately go to the name text field
        Platform.runLater(() -> anchorPane.requestFocus());

        getGameEngine().setStartingBalance();
        this.balance = getGameEngine().getStartingBalance();

        balanceLabel.setText("Balance: $" + balance);

        List<Button> carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);
        List<Button> selectedCarButtons = List.of(selectedCar1Button, selectedCar2Button, selectedCar3Button);

        for (int i = 0; i < carButtons.size(); i++) {
            int buttonIndex = i;
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(carButtons, buttonIndex));
            carButtons.get(i).setText(String.valueOf(getGameEngine().getCarService().getDefaultCarsList().get(buttonIndex).getName()));
        }

        for (int i = 0; i < selectedCarButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
            selectedCarButtons.get(i).setOnAction(event ->
                    onSelectedCarButtonClicked(selectedCarButtons, buttonIndex));
        }

        difficultyGroup = new ToggleGroup();
        rookieRadioButton.setToggleGroup(difficultyGroup);
        proRadioButton.setToggleGroup(difficultyGroup);

        seasonLengthSlider.valueProperty().addListener((observable, oldValue, newValue) ->
                getGameEngine().setSeasonLength(newValue.intValue()));

    }

    public void onCarButtonClicked(List<Button> carButtons, int carIndex) {
        updateStats(getGameEngine().getCarService().getDefaultCarsList().get(carIndex));
        this.selectedCarIndex = carIndex;
        carButtons.forEach(button -> {
            if (button == carButtons.get(carIndex)) {
                button.setStyle("-fx-background-color: #b3b3b3; -fx-background-radius: 5;");
            } else {
                button.setStyle("");
            }
        });
    }

    public void updateStats(Car car) {
        this.statisticsLabel.setText(car.getName() + " Statistics:");
        this.speedLabel.setText("Speed: " + car.getSpeed() + "kph");
        this.handlingLabel.setText("Handling: " + car.getCurrentHandling().getName());
        this.reliabilityLabel.setText("Reliability: " + car.getCurrentReliability().getName());
        this.fuelLabel.setText("Fuel: " + car.getFuel());
        this.costLabel.setText("Cost: " + car.getCost());
    }

    public void onSelectedCarButtonClicked(List<Button> selectedCarButtons, int CarIndex) {
        CarService carService = getGameEngine().getCarService();
        if (selectedCarIndex != -1) {
            Car selectedCar = carService.getDefaultCarsList().get(selectedCarIndex);
            // Only add the selected rocket to the array of selected rockets if it isn't already in
            // the array.
            if (Arrays.stream(selectedCars).noneMatch(car -> car == selectedCar)) {
                selectedCarButtons.get(CarIndex).setText(selectedCar.getName());
                selectedCars[CarIndex] = selectedCar;
            }
        }
    }

    public void onRookieClicked() {
        this.selectedDifficulty = Difficulty.ROOKIE;
    }

    public void onProClicked() {
        this.selectedDifficulty = Difficulty.PRO;
    }

    public boolean checkValidInputs() {
        if (!checkValidName()) {
            errorMessageLabel.setText("Invalid Name!");
            return false;
        } else if (!checkValidCars()) {
            errorMessageLabel.setText("Select at Least 1 Car!");
            return false;
        } else if (!checkDifficultySet()) {
            errorMessageLabel.setText("Select a Difficulty!");
            return false;
        }
        return true;

    }

    public boolean checkValidName() {
        int nameCharacters = this.nameTextField.getText().length();
        return nameCharacters >= 3 && nameCharacters <= 15;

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