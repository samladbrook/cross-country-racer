package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;

import java.awt.event.ActionEvent;

public class RaceCompletionScreenController extends ScreenController {
    public RaceCompletionScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    @Override
    protected String getTitle() {return "Race Completion Screen";}
    @Override
    protected String getFxmlFile() {return "/fxml/RaceCompletionScreen.fxml";}

    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabel;

    @FXML
    private Label bankBalanceLabel;

    @FXML
    private Label positionLabel;

    @FXML
    private Label durationLabel;

    @FXML
    private Label numRandomEventsLabel;

    @FXML
    private Label prizeMoneyLabel;

    @FXML
    private Button mainMenuButton;

    @FXML
    private Label raceName;

    public void initialize() {
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        mainMenuButton.setOnAction(event -> mainMenuButtonClicked());

        GameEngine engine = getGameEngine();

        positionLabel.setText("Position: " + engine.getLastRacePlacing());
        durationLabel.setText(String.format("Time: %.1f seconds", engine.getLastRaceDuration()));
        numRandomEventsLabel.setText("Random Events: " + engine.getLastRaceRandomEvents());
        prizeMoneyLabel.setText("Prize Money: $" + engine.getLastRacePrizeMoney());
        raceName.setText("Race: " + engine.getLastRaceName());
    }

    @FXML
    public void mainMenuButtonClicked() {
        getGameEngine().mainMenuScreenWanted();
    }
}
