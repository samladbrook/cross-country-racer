package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;
import seng201.team0.models.Car;

import java.util.List;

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

    public void initialize() {

        List<Button> carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);

        //menu bar
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);


//        for (int i; i == 0; i++) {
//            carButtons.get(i).setOnAction(event -> onCarButtonClicked(carButtons, buttonIndex));
//            carButtons.get(i).setText(String.valueOf(defaultCarsList.get(buttonIndex).getName()));
//        }
        for (int i = 0; i < ownedCarsList.size(); i++) {
            Car car = ownedCarsList.get(i);
            if(car != null) {
                int carIndex = i;
                carButtons.get(i).setOnAction(event -> onCarButtonClicked(ownedCarsList, carIndex, carButtons));
                carButtons.get(i).setText(String.valueOf(ownedCarsList.get(carIndex).getName()));
                carButtons.get(carIndex).setVisible(true);
            }

        }

    }

    public void onCarButtonClicked(List<Car> ownedCarsList, int carIndex, List<Button> carButtons) {
//        Clicking change button look????
//        Would be here
        updateParts(ownedCarsList, carIndex);

    }

    public void updateParts(List<Car> ownedCarsList, int carIndex) {
        Car selectedCar = ownedCarsList.get(carIndex);
        selectedPartsLabel.setText("Selected parts for " + selectedCar.getName() + ":");


    }
}
