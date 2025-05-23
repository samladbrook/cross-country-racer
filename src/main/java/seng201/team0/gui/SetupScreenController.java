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

/**
 * Controller for the Setup Screen
 * Sets cars and input functionality for the user to complete prior to starting the game
 */
public class SetupScreenController extends ScreenController {
    /**
     * initialize the class and pass the game engine
     * @param gameEngine value
     */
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

    /**
     * Method gets called for the Continue button onAction
     * Tells game engine to start new game with passed through information
     */
    @FXML
    public void onContinueClicked() {
        if (checkValidInputs()) {
            ArrayList<Car> cleanCarsList = cleanSelectedCarsList(this.selectedCars);
            getGameEngine().startNewGame(this.nameTextField.getText(), this.balance, cleanCarsList, this.selectedDifficulty);
        }
    }

    /**
     * Method gets called for the Clear Cars button onAction
     * Clears selected cars list, updates the players balance and calls initialize for a refresh
     */
    @FXML
    public void onClearCarsClicked() {
        if (selectedDifficulty != null) {
            removeSelectedCars();

            this.balance = getSelectedDifficulty().getStartingBalance();
            updateBalanceLabel();

            initialize();
        }
    }

    /**
     * Method gets called when Rookie radio button is clicked
     * Calls method to set game difficulty
     */
    @FXML
    public void onRookieClicked() {
        setDifficulty(Difficulty.ROOKIE);
    }

    /**
     * Method gets called when Pro radio button is clicked
     * Calls method to set game difficulty
     */
    @FXML
    public void onProClicked() {
        setDifficulty(Difficulty.PRO);
    }

    private Difficulty selectedDifficulty;
    private int selectedCarIndex;
    private final Car[] selectedCars = new Car[3];
    private int balance;
    private List<Car> defaultCarList;

    /**
     * Initialize method
     * Initializes variables in a use able form
     * Sets up Car and Selected Car buttons onActions
     * Sets up name, difficulty and season length
     */
    public void initialize() {
//        So cursor doesn't immediately go to the name text field
        Platform.runLater(() -> anchorPane.requestFocus());

        this.selectedCarIndex = -1;

        List<Button> selectedCarButtons = List.of(selectedCar1Button, selectedCar2Button, selectedCar3Button);

        this.defaultCarList = getGameEngine().getCarService().getDefaultCarsList();

//        Calls method to sort out the car buttons
        carButtonInitializer();

//        Loops through and sets text and onAction for each of the selected cars
        for (int i = 0; i < selectedCarButtons.size(); i++) {
            int buttonIndex = i;
            selectedCarButtons.get(i).setText("Car " + (i+1));
            selectedCarButtons.get(i).setOnAction(event ->
                    onSelectedCarButtonClicked(selectedCarButtons, buttonIndex));
        }

//        Setting up toggle group difficulty's
        difficultyGroup = new ToggleGroup();
        rookieRadioButton.setToggleGroup(difficultyGroup);
        proRadioButton.setToggleGroup(difficultyGroup);

        errorMessageLabel.setText("");
        //set defualt season length
        getGameEngine().setSeasonLength(5);
//        Adding listener to seasonLengthSlider
        seasonLengthSlider.valueProperty().addListener((observable, oldValue, newValue) ->
                getGameEngine().setSeasonLength(newValue.intValue()));

    }

    /**
     * Method sets car text, onAction, and visibility
     * Will grey out cars that the player cannot afford
     */
    public void carButtonInitializer() {
        List<Button> carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);
        for (int i = 0; i < carButtons.size(); i++) {
            int carButtonIndex = i;
            Button carButton = carButtons.get(i);
            carButton.setOnAction(event -> onCarButtonClicked(carButtonIndex));
            carButton.setText(String.valueOf(defaultCarList.get(i).getName()));
            carButton.setDisable(false);
//            Checking if player can afford car
            if (defaultCarList.get(i).getCost() > balance && checkDifficultySet()) {
                carButton.setDisable(true);
            }
        }
    }

    /**
     * get the selected diff
     * @return value
     */
    public Difficulty getSelectedDifficulty() {
        return selectedDifficulty;
    }

    /**
     * Method gets called when a car button is clicked
     * Calls the updateStates method for the car
     * @param carIndex carIndex gets passed through
     */
    public void onCarButtonClicked(int carIndex) {
        updateStats(getGameEngine().getCarService().getDefaultCarsList().get(carIndex));
            this.selectedCarIndex = carIndex;
    }

    /**
     * Method removes all selected cars from selectedCars list
     */
    public void removeSelectedCars() {
        Arrays.fill(selectedCars, null);
    }

    /**
     * Method sets text for all the stats of a car
     * @param car gets passed through
     */
    public void updateStats(Car car) {
        this.statisticsLabel.setText(car.getName() + " Statistics:");
        this.speedLabel.setText("Speed: " + car.getAdjustedSpeed() + "kph");
        this.handlingLabel.setText("Handling: " + car.getCurrentHandling().getQualityMeasure());
        this.reliabilityLabel.setText("Reliability: " + car.getCurrentReliability().getQualityMeasure()*100/8 + "%");
        this.fuelLabel.setText("Fuel range: " + car.getRange() + "km");
        this.costLabel.setText("Cost: $" + car.getCost());
        this.descriptionLabel.setText("Description: " + car.getDescription());
    }

    /**
     * Method sets car as brought
     * Checks are made to ensure player doesn't already have the car selected and that the difficulty is selected
     * @param selectedCarButtons gets passed through
     * @param CarIndex gets passed through as what car the player is trying to buy
     */
    public void onSelectedCarButtonClicked(List<Button> selectedCarButtons, int CarIndex) {
        CarService carService = getGameEngine().getCarService();
        if (selectedCarIndex != -1) {
            Car selectedCar = carService.getDefaultCarsList().get(selectedCarIndex);
//            Checking if difficulty is set and if car is already added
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


    /**
     * set selected diff
     * @param difficulty value
     */
    public void setDifficulty(Difficulty difficulty) {
//        Checking if difficulty hasn't been set before
        if (this.selectedDifficulty != null) {
            removeSelectedCars();
        }

        this.selectedDifficulty = difficulty;
        this.balance = difficulty.getStartingBalance();
        updateBalanceLabel();

        initialize();
    }

    /**
     * Method updates players balance
     * @param value is passed through as how much a car cost
     *              value will be negative
     */
    public void updateBalance(int value) {
        this.balance += value;
        updateBalanceLabel();
    }

    /**
     * Method updates balance label to current balance
     */
    public void updateBalanceLabel() {
        balanceLabel.setText("Balance: $" + this.balance);
    }

    /**
     * Method checks all required inputs have been completed
     * Sets error message label as relevant error message
     * @return boolean value true if player is all good to continue, false if not
     */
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

    /**
     * Method checks length of name to ensure it is between 3 and 15
     * Also calls method to check if there are any special characters
     * @return boolean value true if name is valid, false if not
     */
    public boolean checkValidName() {
        String nameString = this.nameTextField.getText();
        int nameCharacters = nameString.length();
        return nameCharacters >= 3 && nameCharacters <= 15 && !containsSpecialCharacters(nameString);
    }

    /**
     * Method checks if name string contains any special characters
     * @param string is name string
     * @return boolean value false if string doesn't contain special characters, true if it does
     */
    public boolean containsSpecialCharacters(String string) {
        return string.matches(".*[^a-zA-Z0-9 ].*");
    }

    /**
     * Method checks there is at least one car selected
     * @return boolean value true if there is at least one car
     */
    public boolean checkValidCars() {
        int nullCount = 0;
        for (Car car :selectedCars) {
            if (car == null) {
                nullCount += 1;
            }
        }
        return nullCount < 3;
    }

    /**
     * Checks if difficulty is set
     * @return boolean value
     */
    public boolean checkDifficultySet() {
        return this.selectedDifficulty != null;
    }

    /**
     * Method turns selected cars into a clean list without nulls
     * @param selectedCars passed through as users purchased cars
     * @return clean list
     */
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