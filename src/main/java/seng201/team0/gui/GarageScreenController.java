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

public class GarageScreenController extends ScreenController {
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

    @FXML
    public void onMainMenuClicked() {
        getGameEngine().mainMenuScreenWanted();
    }

    @FXML
    public void onTiresUpdated() {
        if (selectedCar != null) {
            PartQuality partQuality = tiresChoiceBox.getValue();
            selectedCar.updateCurrentPart(PartType.TIRES, partQuality);
        }
    }

    @FXML
    public void onBrakesUpdated() {
        if (selectedCar != null) {
            PartQuality partQuality = brakesChoiceBox.getValue();
            selectedCar.updateCurrentPart(PartType.BRAKES, partQuality);
        }
    }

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

    public void initialize() {

        ownedCarsList = getGameEngine().getPlayer().getOwnedCarsList();

        carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);

        currentCarButton.setText(getGameEngine().getPlayer().getCurrentSelectedCar().getName());

        //menu bar
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);

        for (int i = 0; i < ownedCarsList.size(); i++) {
            Car car = ownedCarsList.get(i);
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(car));
            carButtons.get(i).setText(String.valueOf(car.getName()));
            carButtons.get(i).setVisible(true);
        }
    }

    public void onCarButtonClicked(Car car) {
        selectedCar = car;
        updateParts(selectedCar);
        currentCarButton.setOnAction(event -> onSelectedCarButtonClicked(selectedCar));
    }

    public void onSelectedCarButtonClicked(Car car) {
        currentCarButton.setText(car.getName());
        getGameEngine().getPlayer().setCurrentSelectedCar(car);
    }

    public void updateParts(Car car) {
        selectedPartsLabel.setText("Selected parts for " + car.getName() + ":");

        Map<PartType, ChoiceBox<PartQuality>> partsMappedChoicebox = Map.of(
                PartType.TIRES, tiresChoiceBox,
                PartType.BRAKES, brakesChoiceBox,
                PartType.ENGINE, engineChoiceBox
        );

        Map<PartType, PartQuality> partTypePartQualityMap = Map.of(
                PartType.TIRES, car.getCurrentSpeed(),
                PartType.BRAKES, car.getCurrentHandling(),
                PartType.ENGINE, car.getCurrentReliability()
        );

        for (Map.Entry<PartType, ChoiceBox<PartQuality>> entry : partsMappedChoicebox.entrySet()) {
            ChoiceBox<PartQuality> choiceBox = entry.getValue();
            choiceBox.getItems().clear();
            choiceBox.setValue(PartQuality.OK);
            for (Part part : car.getOwnedParts()) {
                if (part.getPartType() == entry.getKey() && part.getPartQuality() == partTypePartQualityMap.get(entry.getKey())) {
                    choiceBox.setValue(partTypePartQualityMap.get(entry.getKey()));
                }
            }
            for (Part part : car.getOwnedParts()) {
                PartType partType = part.getPartType();
                if (partType == entry.getKey()) {
                    choiceBox.getItems().add(part.getPartQuality());
                }
            }
            FXCollections.sort(choiceBox.getItems());
        }
    }
}
