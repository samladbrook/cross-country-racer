package seng201.team0.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.layout.Pane;
import seng201.team0.GameEngine;
import seng201.team0.models.*;

import java.util.List;
import java.util.Map;

public class ShopScreenController extends ScreenController{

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
    //

    @FXML
    private Button mainMenuButton;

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
    private Label garageSpaceLabel;

    @FXML
    private Button buyPartsButton;

    @FXML
    private Button sellPartsButton;

    @FXML
    private Tab tiresTab;

    @FXML
    private Tab brakesTab;

    @FXML
    private Tab engineTab;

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

    @FXML
    public void onMainMenuClicked() {
        getGameEngine().mainMenuScreenWanted();
    }

    @FXML
    public void onBuyPartsButtonClicked() {
        Car car = defaultCarsList.get(selectedCarIndex);
        List<PartActionResult> partActionResult = getGameEngine().getPartShopService().onPartActionButtonClicked(car, true, partsMappedCheckbox, qualities);
        displayPartActionResult(car, partActionResult);
    }

    @FXML
    public void onSellPartsButtonClicked() {
        Car car = defaultCarsList.get(selectedCarIndex);
        List<PartActionResult> partActionResult = getGameEngine().getPartShopService().onPartActionButtonClicked(car, false, partsMappedCheckbox, qualities);
        displayPartActionResult(car, partActionResult);
    }

    private int selectedCarIndex = -1;

    private List<Car> defaultCarsList = getGameEngine().getCarService().getDefaultCarsList();
    private List<Car> ownedCarsList = getGameEngine().getPlayer().getOwnedCarsList();

    private Map<PartType, List<CheckBox>> partsMappedCheckbox;
    private Map<PartType, List<Label>> partsMappedOwnershipLabels;

    private List<PartQuality> qualities = List.of(PartQuality.OK, PartQuality.GOOD, PartQuality.GREAT);

    private List<CheckBox> tiresCheckBoxes;
    private List<CheckBox> brakesCheckBoxes;
    private List<CheckBox> engineCheckBoxes;

    private List<Label> tiresOwnershipLabels;
    private List<Label> brakesOwnershipLabels;
    private List<Label> engineOwnershipLabels;

    public void initialize() {
//        So cursor doesn't immediately go to the name text field
        Platform.runLater(() -> anchorPane.requestFocus());

        //menu bar
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);

        List<Button> carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);
        List<Button> carActionButtons = List.of(car1ActionButton, car2ActionButton, car3ActionButton, car4ActionButton, car5ActionButton, car6ActionButton);

        for (int i = 0; i < carButtons.size(); i++) {
            int buttonIndex = i;
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(carButtons, buttonIndex));
            carButtons.get(i).setText(String.valueOf(defaultCarsList.get(buttonIndex).getName()));
        }

        for (int i = 0; i < carActionButtons.size(); i++) {
            int ActionButtonIndex = i;
            carActionButtons.get(i).setOnAction(event -> onCarActionButtonClicked(carActionButtons, ActionButtonIndex));
            actionButtonText(carActionButtons, ActionButtonIndex);
        }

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

    public void onCarButtonClicked(List<Button> carButtons, int carIndex) {
        this.selectedCarIndex = carIndex;
        Car car = defaultCarsList.get(carIndex);
        updateStats(car);
        getGameEngine().getPartShopService().setParts(car, partsMappedCheckbox, partsMappedOwnershipLabels, qualities);
    }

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

    public void displayPartActionResult(Car car, List<PartActionResult> partActionResultList) {
        for (PartActionResult partActionResult : partActionResultList) {
            switch (partActionResult) {
                case SUCCESS_BUY, SUCCESS_SELL:
                    partsErrorLabel.setText("");
                    break;
                case INSUFFICIENT_FUNDS:
                    partsErrorLabel.setText("Insufficient funds!");
                    break;
                case PART_OWNED:
                    partsErrorLabel.setText("Part is already owned!");
                    break;
                case PART_NOT_OWNED:
                    partsErrorLabel.setText("Part is not owned");
                    break;
                case NO_PART_SELECTED:
                    partsErrorLabel.setText("No parts selected");
                    break;
            }
        }

        getGameEngine().getPartShopService().setParts(car, partsMappedCheckbox, partsMappedOwnershipLabels, qualities);
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
    }

    public void onCarActionButtonClicked(List<Button> carButtons, int carIndex) {
        Car car = defaultCarsList.get(carIndex);
        updateStats(car);

        if (!getGameEngine().getShopService().carOwnedCheck(carIndex)) {
            CarActionResult carBuyResult = getGameEngine().getShopService().tryBuyCar(car);
            if (carBuyResult == CarActionResult.SUCCESS_BUY) {
                getGameEngine().getPartShopService().setParts(car, partsMappedCheckbox, partsMappedOwnershipLabels, qualities);
            } else if (carBuyResult == CarActionResult.INSUFFICIENT_FUNDS) {
                carsErrorLabel.setText("Insufficient funds!");
            } else if (carBuyResult == CarActionResult.GARAGE_FULL){
                carsErrorLabel.setText("Garage full!");
            } else {
                System.out.println(CarActionResult.UNKNOWN_ERROR);
            }
        } else {
            CarActionResult carSellResult = getGameEngine().getShopService().trySellCar(car);
            if (carSellResult == CarActionResult.SUCCESS_SELL) {
                getGameEngine().getPartShopService().setParts(car, partsMappedCheckbox, partsMappedOwnershipLabels, qualities);
            } else if (carSellResult == CarActionResult.CAR_NOT_OWNED){
                carsErrorLabel.setText("You must have at least one car owned");
            } else {
                System.out.println(CarActionResult.UNKNOWN_ERROR);
            }
        }
        initialize();
    }

    public void actionButtonText(List<Button> carActionButtons, int carIndex) {
        if (getGameEngine().getShopService().carOwnedCheck(carIndex)) {
            carActionButtons.get(carIndex).setText("Sell $" + defaultCarsList.get(carIndex).getCost());
        } else {
            carActionButtons.get(carIndex).setText("Buy $" + defaultCarsList.get(carIndex).getCost());
        }
    }

    public void updateStats(Car car) {
        this.statisticsLabel.setText(car.getName() + " Statistics:");
        this.priceLabel.setText("Price: " + car.getCost());
        this.speedLabel.setText("Speed: " + car.getSpeed() + "kph");
        this.handlingLabel.setText("Handling: " + car.getCurrentHandling().getName());
        this.reliabilityLabel.setText("Reliability: " + car.getCurrentReliability().getName());
        this.fuelLabel.setText("Fuel: " + car.getRange());
    }


    public void updateGarageSpace() {
        int numCars = getGameEngine().getPlayer().getNumOwnedCars();
        garageSpaceLabel.setText("Garage Space " + numCars + "/5");
    }

//    public void clearErrorMessage() {
//        partsErrorLabel.setText("");
//    }

//    public void errorLabelStatus() {
//
//        carErrorLabel.setText("");
//    }


}
