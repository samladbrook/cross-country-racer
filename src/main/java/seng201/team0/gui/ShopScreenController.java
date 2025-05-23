package seng201.team0.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import seng201.team0.GameEngine;
import seng201.team0.models.*;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Controller class for the Shop screen in the game's GUI.
 * Handles buying and selling cars and parts
 * Also displays car statistics
 */
public class ShopScreenController extends ScreenController{

    /**
     * Constructor for ShopScreenController
     * @param gameEngine gets passed through
     */
    public ShopScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/ShopScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Shop";
    }

    //code for menu bar
    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabel;

    @FXML
    private Label bankBalanceLabel;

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
    private Button car1ActionButton;

    @FXML
    private Button car2ActionButton;

    @FXML
    private Button car3ActionButton;

    @FXML
    private Button car4ActionButton;

    @FXML
    private Button car5ActionButton;

    @FXML
    private Button car6ActionButton;

    @FXML
    private Label statisticsLabel;

    @FXML
    private Label priceLabel;

    @FXML
    private Label speedLabel;

    @FXML
    private Label handlingLabel;

    @FXML
    private Label reliabilityLabel;

    @FXML
    private Label fuelLabel;

    @FXML
    private Label descriptionLabel;

    @FXML
    private Label garageSpaceLabel;

    @FXML
    private CheckBox tiresOkCheckBox;

    @FXML
    private Label ownershipTiresOkLabel;

    @FXML
    private CheckBox tiresGoodCheckBox;

    @FXML
    private Label ownershipTiresGoodLabel;

    @FXML
    private CheckBox tiresGreatCheckBox;

    @FXML
    private Label ownershipTiresGreatLabel;

    @FXML
    private CheckBox brakesOkCheckBox;

    @FXML
    private Label ownershipBrakesOkLabel;

    @FXML
    private CheckBox brakesGoodCheckBox;

    @FXML
    private Label ownershipBrakesGoodLabel;

    @FXML
    private CheckBox brakesGreatCheckBox;

    @FXML
    private Label ownershipBrakesGreatLabel;

    @FXML
    private CheckBox engineOkCheckBox;

    @FXML
    private Label ownershipEngineOkLabel;

    @FXML
    private CheckBox engineGoodCheckBox;

    @FXML
    private Label ownershipEngineGoodLabel;

    @FXML
    private CheckBox engineGreatCheckBox;

    @FXML
    private Label ownershipEngineGreatLabel;

    @FXML
    private Pane anchorPane;

    @FXML
    private Label partsErrorLabel;

    @FXML
    private Label carsErrorLabel;

    /**
     * Method gets called for the main menus button onAction
     * Tells game engine that main menu screen is wanted
     */
    @FXML
    public void onMainMenuClicked() {
        getGameEngine().mainMenuScreenWanted();
    }

    /**
     * Handles buying selected parts for the currently selected car
     */
    @FXML
    public void onBuyPartsButtonClicked() {
        if (selectedCarIndex != -1) {
            Car car = defaultCarsList.get(selectedCarIndex);
            List<PartActionResult> partActionResult = getGameEngine().getPartShopService().onPartActionButtonClicked(car, true, partsMappedCheckbox, qualities);
            displayPartActionResult(car, partActionResult);
        }
    }

    /**
     * Handles selling selected parts for the currently selected car
     */
    @FXML
    public void onSellPartsButtonClicked() {
        if (selectedCarIndex != -1) {
            Car car = defaultCarsList.get(selectedCarIndex);
            List<PartActionResult> partActionResult = getGameEngine().getPartShopService().onPartActionButtonClicked(car, false, partsMappedCheckbox, qualities);
            displayPartActionResult(car, partActionResult);
        }
    }

    private int selectedCarIndex = -1;

    private final List<Car> defaultCarsList = getGameEngine().getCarService().getDefaultCarsList();

    private Map<PartType, List<CheckBox>> partsMappedCheckbox;
    private Map<PartType, List<Label>> partsMappedOwnershipLabels;

    private List<PartQuality> qualities = List.of(PartQuality.OK, PartQuality.GOOD, PartQuality.GREAT);

    private List<CheckBox> tiresCheckBoxes;
    private List<CheckBox> brakesCheckBoxes;
    private List<CheckBox> engineCheckBoxes;

    private List<Label> tiresOwnershipLabels;
    private List<Label> brakesOwnershipLabels;
    private List<Label> engineOwnershipLabels;

    /**
     * Initialize method
     * Initializes variables in a use able form
     * Sets up Car and Car action buttons
     * Sets up parts labels and checkboxes
     */
    public void initialize() {
//        So cursor doesn't immediately go to the name text field
        Platform.runLater(() -> anchorPane.requestFocus());

        //menu bar
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);

        List<Button> carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);
        List<Button> carActionButtons = List.of(car1ActionButton, car2ActionButton, car3ActionButton, car4ActionButton, car5ActionButton, car6ActionButton);

//        Sets text and onAction for each car
        for (int i = 0; i < carButtons.size(); i++) {
            int buttonIndex = i;
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(buttonIndex));
            carButtons.get(i).setText(String.valueOf(defaultCarsList.get(buttonIndex).getName()));
        }

//        Sets text and onAction for each car action button
        for (int i = 0; i < carActionButtons.size(); i++) {
            int ActionButtonIndex = i;
            carActionButtons.get(i).setOnAction(event -> onCarActionButtonClicked(ActionButtonIndex));
            actionButtonText(carActionButtons, ActionButtonIndex);
        }

//        Setting up lists
        tiresCheckBoxes = List.of(tiresOkCheckBox, tiresGoodCheckBox, tiresGreatCheckBox);
        brakesCheckBoxes = List.of(brakesOkCheckBox, brakesGoodCheckBox, brakesGreatCheckBox);
        engineCheckBoxes = List.of(engineOkCheckBox, engineGoodCheckBox, engineGreatCheckBox);

        tiresOwnershipLabels = List.of(ownershipTiresOkLabel, ownershipTiresGoodLabel, ownershipTiresGreatLabel);
        brakesOwnershipLabels = List.of(ownershipBrakesOkLabel, ownershipBrakesGoodLabel, ownershipBrakesGreatLabel);
        engineOwnershipLabels = List.of(ownershipEngineOkLabel, ownershipEngineGoodLabel, ownershipEngineGreatLabel);

        qualities = List.of(PartQuality.OK, PartQuality.GOOD, PartQuality.GREAT);

        buildPartMaps();
        updateGarageSpace();
    }

    /**
     * Method handles what happens when a car button is clicked
     * Stats and available parts are updated
     * @param carIndex car index of car that was clicked
     */
    public void onCarButtonClicked(int carIndex) {
        this.selectedCarIndex = carIndex;
        Car car = defaultCarsList.get(carIndex);
        updateStats(car);
        getGameEngine().getPartShopService().setParts(car, partsMappedCheckbox, partsMappedOwnershipLabels, qualities);
    }

    /**
     * Constructs mappings between PartTypes and their corresponding checkboxes and labels
     */
    public void buildPartMaps() {
        partsMappedCheckbox = Map.of(
                PartType.TIRES, tiresCheckBoxes,
                PartType.BRAKES, brakesCheckBoxes,
                PartType.ENGINE, engineCheckBoxes
        );

        partsMappedOwnershipLabels = Map.of(
                PartType.TIRES, tiresOwnershipLabels,
                PartType.BRAKES, brakesOwnershipLabels,
                PartType.ENGINE, engineOwnershipLabels
        );
    }

    /**
     * Method displays the result of part action
     * Shows error messages as needed
     * @param car current selected car
     * @param partActionResultList list of all results from the action
     */
    public void displayPartActionResult(Car car, List<PartActionResult> partActionResultList) {
        Set<String> messages = new LinkedHashSet<>();

        for (PartActionResult partActionResult : partActionResultList) {
            switch (partActionResult) {
                case INSUFFICIENT_FUNDS:
                    messages.add("Insufficient funds!");
                    break;
                case PART_OWNED:
                    messages.add("Part is already owned!");
                    break;
                case PART_NOT_OWNED:
                    messages.add("Part is not owned");
                    break;
                default:
                    {}
                    break;
            }
        }

//        Displaying the error messages
        if (messages.isEmpty()) {
            partsErrorLabel.setText("");
        } else {
            partsErrorLabel.setText(String.join("\n", messages));
        }

        getGameEngine().getPartShopService().setParts(car, partsMappedCheckbox, partsMappedOwnershipLabels, qualities);
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
    }

    /**
     * Method gets called when a car action button is clicked
     * Handles a buy or sell of a car
     * Displays relevant error messages as needed
     * @param carIndex car trying to action (buy or sell)
     */
    public void onCarActionButtonClicked(int carIndex) {
        Car car = defaultCarsList.get(carIndex);
        updateStats(car);

        if (!getGameEngine().getShopService().carOwnedCheck(carIndex)) {
            CarActionResult carBuyResult = getGameEngine().getShopService().tryBuyCar(car);
            switch (carBuyResult) {
                case SUCCESS_BUY:
                    getGameEngine().getPartShopService().setParts(car, partsMappedCheckbox, partsMappedOwnershipLabels, qualities);
                    carsErrorLabel.setText("");
                    break;
                case INSUFFICIENT_FUNDS:
                    carsErrorLabel.setText("Insufficient funds!");
                    break;
                case GARAGE_FULL:
                    carsErrorLabel.setText("Garage full!");
                    break;
            }
        } else {
            CarActionResult carSellResult = getGameEngine().getShopService().trySellCar(car);
            switch (carSellResult) {
                case SUCCESS_SELL:
                    getGameEngine().getPartShopService().setParts(car, partsMappedCheckbox, partsMappedOwnershipLabels, qualities);
                    carsErrorLabel.setText("");
                    break;
                case CAR_NOT_OWNED:
                    carsErrorLabel.setText("You must have at least one car owned");
                    break;
            }
        }
        initialize();
    }

    /**
     * Updates action button text through if the car can only be bought or sold
     * Updating text
     * @param carActionButtons List of action buttons
     * @param carIndex Car index of action on
     */
    public void actionButtonText(List<Button> carActionButtons, int carIndex) {
        if (getGameEngine().getShopService().carOwnedCheck(carIndex)) {
            carActionButtons.get(carIndex).setText("Sell $" + defaultCarsList.get(carIndex).getCost());
        } else {
            carActionButtons.get(carIndex).setText("Buy $" + defaultCarsList.get(carIndex).getCost());
        }
    }

    /**
     * Method updates the labels to show statistics for the selected car
     * @param car the selected car
     */
    public void updateStats(Car car) {
        this.statisticsLabel.setText(car.getName() + " Statistics:");
        this.priceLabel.setText("Price: $" + car.getCost());
        this.speedLabel.setText("Speed: " + car.getAdjustedSpeed() + "kph");
        this.handlingLabel.setText("Handling: " + car.getCurrentHandling().getQualityMeasure());
        this.reliabilityLabel.setText("Reliability: " + car.getCurrentReliability().getQualityMeasure()*100/8 + "%");
        this.fuelLabel.setText("Fuel: " + car.getRange() + "km");
        this.descriptionLabel.setText("Description: " + car.getDescription());
    }

    /**
     * Method updates garage space to show number of cars the player owns
     */
    public void updateGarageSpace() {
        int numCars = getGameEngine().getPlayer().getNumOwnedCars();
        garageSpaceLabel.setText("Garage Space " + numCars + "/5");
    }
}
