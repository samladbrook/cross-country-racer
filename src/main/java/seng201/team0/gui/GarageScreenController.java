package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;
import seng201.team0.models.*;
import seng201.team0.models.Part;

import java.util.List;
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

    private List<Car> ownedCarsList = getGameEngine().getPlayer().getOwnedCarsList();

    private int selectedCarIndex;

    private List<ChoiceBox<PartQuality>> choiceBoxs;

    public void initialize() {

//        this.choiceBoxs = List.of(tiresChoiceBox, brakesChoiceBox, suspensionChoiceBox);

//        tiresChoiceBox.getItems().setAll("Item 1", "Item 2");
//        tiresChoiceBox.setValue("Item 1");
//        tiresChoiceBox.getItems().setAll(ownedCarsList.getFirst().getCurrentPart());
//        System.out.println(ownedCarsList.getFirst().getPart(PartType.TIRES).getOwnedQualitys());
//        ownedCarsList.getFirst().getPart(PartType.TIRES).buyQuality(PartQuality.GOOD);
//        System.out.println(ownedCarsList.getFirst().getPart(PartType.TIRES).getOwnedQualitys());
//        tiresChoiceBox.getItems().setAll();

//        System.out.println(getGameEngine().getPlayer().getCurrentSelectedCar().getHandling().getValue());

        List<Button> carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);

        currentCarButton.setText(getGameEngine().getPlayer().getCurrentSelectedCar().getName());
        currentCarButton.setOnAction(event -> onCarButtonClicked(ownedCarsList, 0, carButtons));

        //menu bar
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);

        for (int i = 0; i < ownedCarsList.size(); i++) {
            Car car = ownedCarsList.get(i);
            int carIndex = i;
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(ownedCarsList, carIndex, carButtons));
            carButtons.get(i).setText(String.valueOf(ownedCarsList.get(carIndex).getName()));
            carButtons.get(carIndex).setVisible(true);

        }

        currentCarButton.setOnAction(event -> onSelectedCarButtonClicked(this.selectedCarIndex));

        updateParts(getGameEngine().getPlayer().getCurrentSelectedCar());

    }

    public void onCarButtonClicked(List<Car> ownedCarsList, int carIndex, List<Button> carButtons) {
//        Clicking change button look????
//        Would be here
        this.selectedCarIndex = carIndex;
        Car selectedCar = ownedCarsList.get(carIndex);
        updateParts(selectedCar);

    }

    public void onSelectedCarButtonClicked(int carIndex) {
        currentCarButton.setText(ownedCarsList.get(carIndex).getName());
        getGameEngine().getPlayer().setCurrentSelectedCar(ownedCarsList.get(carIndex));
    }

    public void updateParts(Car selectedCar) {
        selectedPartsLabel.setText("Selected parts for " + selectedCar.getName() + ":");

//        for (Object choiceBox : choiceBoxs) {
//            System.out.print(choiceBox);
//        }



        Set<PartQuality> ownedTireQualitys = ownedCarsList.getFirst().getPart(PartType.TIRES).getOwnedQualitys();
        for (PartQuality partQuality : ownedTireQualitys) {
            tiresChoiceBox.getItems().add(partQuality);
        }

        Set<PartQuality> ownedBrakeQualitys = ownedCarsList.getFirst().getPart(PartType.BRAKES).getOwnedQualitys();
        for (PartQuality partQuality : ownedBrakeQualitys) {
            brakesChoiceBox.getItems().add(partQuality);
        }

        Set<PartQuality> ownedEngineQualitys = ownedCarsList.getFirst().getPart(PartType.ENGINE).getOwnedQualitys();
        for (PartQuality partQuality : ownedEngineQualitys) {
            engineChoiceBox.getItems().add(partQuality);
        }


    }
}
