package seng201.team0.gui;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.layout.Pane;
import seng201.team0.GameEngine;
import seng201.team0.models.*;
import seng201.team0.services.ShopService;

import java.util.List;
import java.util.Map;
import java.util.stream.StreamSupport;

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
        checkTickedParts(car, true);
    }

    @FXML
    public void onSellPartsButtonClicked() {
        Car car = defaultCarsList.get(selectedCarIndex);
        checkTickedParts(car, false);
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

        updateGarageSpace();
    }

    public void onCarButtonClicked(List<Button> carButtons, int carIndex) {
        this.selectedCarIndex = carIndex;
        Car car = defaultCarsList.get(carIndex);
        updateStats(car);
        setParts(car);
    }

    public void setParts(Car car) {

        boolean carIsOwned = ownedCarsList.contains(car);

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

        for (Map.Entry<PartType, List<Label>> entry : partsMappedOwnershipLabels.entrySet()) {
            List<CheckBox> checkBoxes = partsMappedCheckbox.get(entry.getKey());
            List<Label> partTypeLabels = entry.getValue();
            PartType partType = entry.getKey();

            for (int i = 0; i < qualities.size(); i++) {
                CheckBox checkBox = checkBoxes.get(i);
                PartQuality quality = qualities.get(i);
                Label partOwnershipLabel = partTypeLabels.get(i);

                checkBox.setDisable(!carIsOwned);
                checkBox.setSelected(false);

                if (quality != PartQuality.OK) {
                    checkBox.setText(quality.getName() + " ($" + quality.getPrice() + ")");
                } else {
                    checkBox.setText(quality.getName());
                    checkBox.setDisable(true);
                }

                if (car.checkPartOwnership(car, partType, quality) != null && carIsOwned) {
                    partOwnershipLabel.setText("Owned");
                } else {
                    partOwnershipLabel.setText("");
                }
            }
        }
    }

    public void checkTickedParts(Car car, Boolean buyAction) {

        for (Map.Entry<PartType, List<CheckBox>> entry : partsMappedCheckbox.entrySet()) {
            List<CheckBox> checkBoxes = entry.getValue();
            PartType partType = entry.getKey();
            for (int i = 0; i < qualities.size(); i++) {
                CheckBox checkBox = checkBoxes.get(i);
                PartQuality partQuality = PartQuality.values()[i];
                if (checkBox.isSelected()) {
                    if (buyAction) {
                        if (car.checkPartOwnership(car, partType, partQuality) == null) {
                            if (getGameEngine().getPlayer().canAfford(partQuality.getPrice())) {
                                Part part = new Part(partType, partQuality);
                                car.buyPart(part);
                                getGameEngine().getPlayer().updateBalance(-partQuality.getPrice());
                                updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
                            } else {
                                partsErrorLabel.setText("Insufficient funds!");
                            }
                        }
                        else {
                            partsErrorLabel.setText(partType.getPartName() + " " + partQuality.getName() + " quality is already owned");
                        }
                    } else {
                        Part part = car.checkPartOwnership(car, partType, partQuality);
                        if (part != null) {
                            car.sellPart(part);
                            getGameEngine().getPlayer().updateBalance(partQuality.getPrice());
//                            car.updateCurrentPart(partType, partQuality);
                            updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
                        } else {
                            partsErrorLabel.setText(partType.getPartName() + " " + partQuality.getName() + " quality is not owned");
                        }
                    }
                }
            }
        }
        setParts(car);
//        System.out.println(car.getOwnedParts());
        for (Part part : car.getOwnedParts()) {
            System.out.println(part.getPartType() + " " + part.getPartQuality());
        }
    }


    public void onCarActionButtonClicked(List<Button> carButtons, int carIndex) {
        Car car = defaultCarsList.get(carIndex);
        updateStats(car);

        if (!getGameEngine().getShopService().carOwnedCheck(carIndex)) {
            CarActionResult carBuyResult = getGameEngine().getShopService().tryBuyCar(car);
            if (carBuyResult == CarActionResult.SUCCESS_BUY) {
                setParts(car);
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
                setParts(car);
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
        this.fuelLabel.setText("Fuel: " + car.getFuel());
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
