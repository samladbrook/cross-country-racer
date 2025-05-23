package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import seng201.team0.GameEngine;

import java.util.List;

/**
 * Controller for the Final screen
 *
 * This class handles the calculating and the displaying of the final season results
 */
public class FinishScreenController extends ScreenController {
    /**
     * initialize the class and pass the game engine
     * @param gameEngine value
     */
    public FinishScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    @Override
    protected String getTitle() { return "Finish Screen"; }
    @Override
    protected String getFxmlFile() {return "/fxml/FinishScreen.fxml";}

    //FXML vairables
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

    /**
     * This method quits the application
     */
    @FXML
    public void onQuitButtonClicked() {
        getGameEngine().onQuitRequested();
    }

    /**
     * this method is called imediatly to set the text boxs on the screen
     * with the correct values
     */
    public void initialize() {
        //call the method to get placing
        double averagePlacing = averagePlacing();
        //update the menu bar at the top of the page
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        //update the labels
        congratsLabel.setText("Congrats " + getGameEngine().getPlayer().getName() + " on finishing the season!");
        seasonLengthLabel.setText(" " + getGameEngine().getSeasonLength());
        racesLabel.setText(" " + getGameEngine().getSeasonLength());
        averagePlacingLabel.setText(" " + averagePlacing);
        totalPrizeMoneyLabel.setText(" $" + getGameEngine().getTotalEarnings());

    }

    /**
     * this method is used to calculate the average placing over the length of the season
     * @return return the placing value
     */
    public double averagePlacing() {
        List<Integer> playersPlacings = getGameEngine().getPlayersPlacings();
        return playersPlacings.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }
}
