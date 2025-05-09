package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import seng201.team0.GameEngine;
import seng201.team0.models.Car;
import seng201.team0.models.Difficulty;

import java.util.List;

public class SetupScreenController extends ScreenController {
    public SetupScreenController(GameEngine gameEngine) {
        super(gameEngine);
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

    @FXML
    private ToggleGroup difficultyGroup;

    private List<Car> ownedCarsList;

    Difficulty selectedDifficulty;

    private int selectedCarIndex = -1;

    //private GameEngine gameEngine = new GameEngine();

//    @FXML
//    private void onContinueClicked() {
//        getCarManager().onSteupComplete();
//    }

    public void initialize() {

        List<Button> carButtons = List.of(car1Button, car2Button, car3Button, car4Button, car5Button, car6Button);
        List<Button> selectedCarButtons = List.of(selectedCar1Button, selectedCar2Button, selectedCar3Button);

        for (int i = 0; i < carButtons.size(); i++) {
            int buttonIndex = i;
            carButtons.get(i).setOnAction(event -> onCarButtonClicked(carButtons, buttonIndex));
            carButtons.get(i).setText(String.valueOf(getGameEngine().getCarService().getDefultCarsList().get(buttonIndex).getName()));
        }

        difficultyGroup = new ToggleGroup();
        rookieRadioButton.setToggleGroup(difficultyGroup);
        proRadioButton.setToggleGroup(difficultyGroup);

        seasonLengthSlider.valueProperty().addListener((observable, oldValue, newValue) ->
                getGameEngine().setSeasonLength(newValue.intValue()));

    }

    public void onCarButtonClicked(List<Button> carButtons, int carIndex) {
        updateStats(getGameEngine().getCarService().getDefultCarsList().get(carIndex));
        this.selectedCarIndex = carIndex;
        carButtons.forEach(button -> {
            if (button == carButtons.get(carIndex)) {
                button.setStyle("-fx-background-color: #b3b3b3; -fx-background-radius: 5;");
            } else {
                button.setStyle("");
            }
        });
    }

    public void updateStats(Car car) {
        this.speedLabel.setText("Speed: " + car.getSpeed() + "kph");
        this.handlingLabel.setText("Handling: " + car.getHandling());
        this.reliabilityLabel.setText("Reliability: " + car.getReliability());
        this.fuelLabel.setText("Fuel: " + car.getFuel());
        this.costLabel.setText("Cost: " + car.getCost());
        this.upgradesLabel.setText("Parts: " + car.getPartsList());
    }

    public void onContinueClicked() {
        getGameEngine().startNewGame(this.nameTextField.getText(), 100, this.ownedCarsList, this.selectedDifficulty, getGameEngine().getSeasonLength());

    }
    public void onRookieClicked() {
        this.selectedDifficulty = Difficulty.ROOKIE;
    }

    public void onProClicked() {
        this.selectedDifficulty = Difficulty.PRO;
    }



}
