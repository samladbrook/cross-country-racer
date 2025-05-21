package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import seng201.team0.GameEngine;

import java.util.List;

public class FinishScreenController extends ScreenController {
    public FinishScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    @Override
    protected String getTitle() { return "Finish Screen"; }
    @Override
    protected String getFxmlFile() {return "/fxml/FinishScreen.fxml";}

    @FXML Label congratsLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabelMenu;

    @FXML
    private Label bankBalanceLabel;

    @FXML
    private Label seasonLengthLabel;

    @FXML
    private Label racesLabel;

    @FXML
    private Label averagePlacingLabel;

    @FXML
    private Label totalPrizeMoneyLabel;

    @FXML
    private Button quitButton;

    @FXML
    private ProgressBar raceProgressBar;

    @FXML
    private Label eventLabel;

    @FXML
    private Button yesButton;

    @FXML
    private Button noButton;

    @FXML
    public void onQuitButtonClicked() {
        getGameEngine().onQuitRequested();
    }

    public void initialize() {

        double averagePlacing = averagePlacing();

        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);

        congratsLabel.setText("Congrats " + getGameEngine().getPlayer().getName() + " on finishing the season!");
        seasonLengthLabel.setText("Season Length: " + getGameEngine().getSeasonLength());
        racesLabel.setText("Races:");
        averagePlacingLabel.setText("Average Placing: " + averagePlacing);
        totalPrizeMoneyLabel.setText("Total Prize Money: " + getGameEngine().getTotalEarnings());

    }

    public double averagePlacing() {
        List<Integer> playersPlacings = getGameEngine().getPlayersPlacings();
        return playersPlacings.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }
}
