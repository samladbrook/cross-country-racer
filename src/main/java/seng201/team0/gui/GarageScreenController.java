package seng201.team0.gui;

import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;
import seng201.team0.models.*;
import seng201.team0.models.Part;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.StreamSupport;

/**
 * Controller for the Garage Screen
 * Class manages what cars and parts appear in the garage
 * Class also manages the selected car the player chooses for races
 */
public class GarageScreenController extends ScreenController {
    /**
     * Constructor for GarageScreenController
     * @param gameEngine gets passed through
     */
    public GarageScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/GarageScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Garage";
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
    private Label selectedPartsLabel;

    @FXML
    private ChoiceBox<PartQuality> tiresChoiceBox;

    @FXML
    private ChoiceBox<PartQuality> brakesChoiceBox;

    @FXML
    private ChoiceBox<PartQuality> engineChoiceBox;

    @FXML
    private Button currentCarButton;

    /**
     * Method gets called for the main menus button onAction
     * Tells game engine that main menu screen is wanted
     */
    @FXML
    public void onMainMenuClicked() {
        getGameEngine().mainMenuScreenWanted();
    }

    /**
     * Method gets called from Tires choiceBox onAction
     * Calls updateCurrentPart method to update what the current selected quality for Tires is
     */
    @FXML
    public void onTiresUpdated() {
        if (selectedCar != null) {
            PartQuality partQuality = tiresChoiceBox.getValue();
            selectedCar.updateCurrentPart(PartType.TIRES, partQuality);
        }
    }

    /**
     * Method gets called from Brakes choiceBox onAction
     * Calls updateCurrentPart method to update what the current selected quality for Brakes is
     */
    @FXML
    public void onBrakesUpdated() {
        if (selectedCar != null) {
            PartQuality partQuality = brakesChoiceBox.getValue();
            selectedCar.updateCurrentPart(PartType.BRAKES, partQuality);
        }
    }

    /**
     * Method gets called from Engine choiceBox onAction
     * Calls updateCurrentPart method to update what the current selected quality for Engine is
     */
    @FXML
    public void onEngineUpdated() {
        if (selectedCar != null) {
            PartQuality partQuality = engineChoiceBox.getValue();
            selectedCar.updateCurrentPart(PartType.ENGINE, partQuality);
        }
    }

    private List<Car> ownedCarsList;

    private List<Button> carButtons;

    private Car selectedCar;


    /**
     * Initialize method
     * Initializes variables in a use able form
     * Sets owned car buttons text, visibility, and onAction
     */
    public void initialize() {

        ownedCarsList = getGameEngine().getPlayer().getOwnedCarsList();

        carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);

        currentCarButton.setText(getGameEngine().getPlayer().getCurrentSelectedCar().getName());

//        Menu bar gets refreshed
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);

//        Looping through owned cars
        for (int i = 0; i < ownedCarsList.size(); i++) {
            Car car = ownedCarsList.get(i);
//            Setting onAction, text, and visibility
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(car));
            carButtons.get(i).setText(String.valueOf(car.getName()));
            carButtons.get(i).setVisible(true);
        }
    }

    /**
     * Method gets called when a car button is clicked
     * Calls update parts and sets onAction for when a selected car button is clicked
     * @param car Car object gets passed through
     */
    public void onCarButtonClicked(Car car) {
        selectedCar = car;
        updateParts(selectedCar);
        currentCarButton.setOnAction(event -> onSelectedCarButtonClicked(selectedCar));
    }

    /**
     * Method gets called when selected car button is clicked
     * Calls player method that sets the car attribute as the current selected car for racing
     * @param car Car object gets passed through
     */
    public void onSelectedCarButtonClicked(Car car) {
        currentCarButton.setText(car.getName());
        getGameEngine().getPlayer().setCurrentSelectedCar(car);
    }

    /**
     * Method updates all the part information for the passed through car
     * @param car Car object gets passed through
     */
    public void updateParts(Car car) {
        selectedPartsLabel.setText("Selected parts for " + car.getName() + ":");

//        Setting mapping for PartType to the ChoiceBox of each PartType
        Map<PartType, ChoiceBox<PartQuality>> partsMappedChoicebox = Map.of(
                PartType.TIRES, tiresChoiceBox,
                PartType.BRAKES, brakesChoiceBox,
                PartType.ENGINE, engineChoiceBox
        );

//        Setting mapping for PartType to current PartQuality
        Map<PartType, PartQuality> partTypePartQualityMap = Map.of(
                PartType.TIRES, car.getCurrentSpeed(),
                PartType.BRAKES, car.getCurrentHandling(),
                PartType.ENGINE, car.getCurrentReliability()
        );

//        Loops over the maps
        for (Map.Entry<PartType, ChoiceBox<PartQuality>> entry : partsMappedChoicebox.entrySet()) {
            ChoiceBox<PartQuality> choiceBox = entry.getValue();
            choiceBox.getItems().clear();
            choiceBox.setValue(PartQuality.OK);

//            Looping over owned parts for car
            for (Part part : car.getOwnedParts()) {
                if (part.getPartType() == entry.getKey() && part.getPartQuality() == partTypePartQualityMap.get(entry.getKey())) {
                    choiceBox.setValue(partTypePartQualityMap.get(entry.getKey()));
                }
                PartType partType = part.getPartType();
                if (partType == entry.getKey()) {
                    choiceBox.getItems().add(part.getPartQuality());
                }
            }

            FXCollections.sort(choiceBox.getItems());
        }
    }
}
