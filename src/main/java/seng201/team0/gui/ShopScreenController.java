package seng201.team0.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.layout.Pane;
import seng201.team0.GameEngine;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.models.PartQuality;
import seng201.team0.models.PartType;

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
        System.out.println("BUYYY");
        checkTickedParts();
    }

    @FXML
    public void onSellPartsButtonClicked() {
        System.out.println("SELLLLLL");
        checkTickedParts();
    }

    private int selectedCarIndex = -1;

    private List<Car> defaultCarsList = getGameEngine().getCarService().getDefaultCarsList();
    private List<Car> ownedCarsList = getGameEngine().getPlayer().getOwnedCarsList();

    private Map<Part, List<CheckBox>> partsMappedCheckbox;
    private Map<Part, List<Label>> partsMappedOwnershipLabels;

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
//        errorLabelStatus();
    }

    public void onCarButtonClicked(List<Button> carButtons, int carIndex) {
        updateStats(defaultCarsList.get(carIndex));
        setParts(defaultCarsList.get(carIndex));
//        clearErrorMessage();
        this.selectedCarIndex = carIndex;
//        carButtons.forEach(button -> {
//            if (button == carButtons.get(carIndex)) {
//                button.setStyle("-fx-background-color: #b3b3b3; -fx-background-radius: 5;");
//            } else {
//                button.setStyle("");
//            }
//        });
//        System.out.println(selectedCarIndex);
    }

    public void setParts(Car car) {

        partsMappedCheckbox = Map.of(
                car.getPart(PartType.TIRES), tiresCheckBoxes,
                car.getPart(PartType.BRAKES), brakesCheckBoxes,
                car.getPart(PartType.ENGINE), engineCheckBoxes
        );

        partsMappedOwnershipLabels = Map.of(
                car.getPart(PartType.TIRES), tiresOwnershipLabels,
                car.getPart(PartType.BRAKES), brakesOwnershipLabels,
                car.getPart(PartType.ENGINE), engineOwnershipLabels
        );

        for (Map.Entry<Part, List<CheckBox>> entry : partsMappedCheckbox.entrySet()) {
            List<CheckBox> checkBoxes = entry.getValue();
            List<Label> ownershipLabels = partsMappedOwnershipLabels.get(entry.getKey());

            for (int i = 0; i < qualities.size(); i++) {
                PartQuality quality = qualities.get(i);
                CheckBox checkBox = checkBoxes.get(i);
                Label ownershipLabel = ownershipLabels.get(i);

                checkBox.setText(quality.getName());
                checkBox.setDisable(false);

                if (checkOwnership(entry.getKey(), quality)) {
                    ownershipLabel.setText("(Owned)");
                }
            }
        }
    }

    public boolean checkOwnership(Part part, PartQuality quality) {
        return part.getOwnedQualitys().contains(quality);
    }

    public void onCarActionButtonClicked(List<Button> carButtons, int carIndex) {
        updateStats(defaultCarsList.get(carIndex));
//        onCarButtonClicked(carButtons, carIndex);

        if (!carOwnedCheck(carIndex)) {
            buyCar(carIndex);
        } else {
            sellCar(carIndex);
        }

        initialize();
    }

    public void actionButtonText(List<Button> carActionButtons, int carIndex) {
        if (carOwnedCheck(carIndex)) {
            carActionButtons.get(carIndex).setText("Sell $" + defaultCarsList.get(carIndex).getCost());
        } else {
            carActionButtons.get(carIndex).setText("Buy $" + defaultCarsList.get(carIndex).getCost());
        }
    }

    public void updateStats(Car car) {
        this.statisticsLabel.setText(car.getName() + " Statistics:");
        this.priceLabel.setText("Price: " + car.getCost());
        this.speedLabel.setText("Speed: " + car.getSpeed() + "kph");
        this.handlingLabel.setText("Handling: " + car.getHandling().getName());
        this.reliabilityLabel.setText("Reliability: " + car.getReliability().getName());
        this.fuelLabel.setText("Fuel: " + car.getFuel());
    }

    public boolean carOwnedCheck(int carIndex) {
        return ownedCarsList.contains(defaultCarsList.get(carIndex));
    }

    public void buyCar(int carIndex) {
        if (defaultCarsList.get(carIndex).getCost() > getGameEngine().getPlayer().getBalance()) {
            carsErrorLabel.setText("Insufficient funds!");
        } else if (getGameEngine().getPlayer().getNumOwnedCars() >= 5) {
            carsErrorLabel.setText("Garage full!");
        } else {
            getGameEngine().getPlayer().addPurchasedCar(defaultCarsList, carIndex);
        }
    }

    public void sellCar(int carIndex) {
        getGameEngine().getPlayer().removeSoldCar(defaultCarsList, carIndex);
    }

    public void checkTickedParts() {
        Car car = defaultCarsList.get(selectedCarIndex);
        if (selectedCarIndex == -1) {
            partsErrorLabel.setText("Please select a car first!");
        }

        for (Map.Entry<Part, List<CheckBox>> entry : partsMappedCheckbox.entrySet()) {
            List<CheckBox> checkBoxes = entry.getValue();

            for (int i = 0; i < qualities.size(); i++) {
                PartQuality quality = qualities.get(i);
                CheckBox checkBox = checkBoxes.get(i);
                if (checkBox.isSelected()) {
                    entry.getKey().buyQuality(quality);
                    checkBox.setSelected(false);
//                    System.out.println(car.getPart(PartType.TIRES).getOwnedQualitys());
                }
            }
        }
        setParts(car);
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
