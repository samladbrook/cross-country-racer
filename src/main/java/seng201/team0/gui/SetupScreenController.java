package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import seng201.team0.CarManager;
import seng201.team0.models.Car;
import seng201.team0.models.Difficulty;
import seng201.team0.models.Player;
import seng201.team0.services.GameEngine;

import java.util.List;

public class SetupScreenController extends ScreenController {

    public SetupScreenController(CarManager manager) {
        super(manager);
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
    private TextField nameTextField;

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
    private Label upgradesLabel;

    @FXML
    private Button mainMenuButton;

    private List<Car> ownedCarsList;

//    @FXML
//    private void onContinueClicked() {
//        getCarManager().onSteupComplete();
//    }

//    public void initialize() {
//
//        GameEngine gameEngine = new GameEngine();
//
//
////        seasonLengthSlider.valueProperty().addListener((observable, oldValue, newValue) ->
////                onSeasonLengthUpdated(newValue.intValue()));
//
//        System.out.println(this.seasonLengthSlider);
//
//
//        Difficulty difficulty = new Difficulty();
//
////        Player player = new Player(this.nameTextField.getText(), 100, this.ownedCarsList, difficulty, this.seasonLengthSlider.getValue());
//    }

//    public Difficulty difficultySelection() {
//
//    }

//    public int onSeasonLengthUpdated(int seasonLength) {
//        return seasonLength;
//    }
//
//    public void onContinueClicked() {
//        gameEngine.startNewGame(this.nameTextField.getText(), 100, this.ownedCarsList, difficulty, onSeasonLengthUpdated())
//    }
    public void onRookieClicked() {

    }

    public void onProClicked() {

    }

    public void onContinueClicked() {

    }
}
