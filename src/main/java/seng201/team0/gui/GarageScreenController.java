package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;
import seng201.team0.models.Car;

import java.util.List;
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
    private ChoiceBox tiresChoiceBox;

    @FXML
    private ChoiceBox brakesChoiceBox;

    @FXML
    private ChoiceBox suspensionChoiceBox;

    @FXML
    private Button currentCarButton;

    @FXML
    public void onMainMenuClicked() {
        getGameEngine().mainMenuScreenWanted();
    }

    private List<Car> ownedCarsList = getGameEngine().getPlayer().getOwnedCarsList();

    private int selectedCarIndex;

    public void initialize() {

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

    }

    public void onCarButtonClicked(List<Car> ownedCarsList, int carIndex, List<Button> carButtons) {
//        Clicking change button look????
//        Would be here
        this.selectedCarIndex = carIndex;
        updateParts(ownedCarsList, carIndex);

    }

    public void onSelectedCarButtonClicked(int carIndex) {
        currentCarButton.setText(ownedCarsList.get(carIndex).getName());
        getGameEngine().getPlayer().setCurrentSelectedCar(ownedCarsList.get(carIndex));
    }

    public void updateParts(List<Car> ownedCarsList, int carIndex) {
        Car selectedCar = ownedCarsList.get(carIndex);
        selectedPartsLabel.setText("Selected parts for " + selectedCar.getName() + ":");

    }
}
