package seng201.team0.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import seng201.team0.GameEngine;
import seng201.team0.models.RacerStatus;

import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller for the Race Completion Screen
 * Displays race results, including position, time, random events, prize money
 */
public class RaceCompletionScreenController extends ScreenController {
    /**
     * initialize the class and pass the game engine
     * @param gameEngine value
     */
    public RaceCompletionScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    @Override
    protected String getTitle() {return "Race Completion Screen";}
    @Override
    protected String getFxmlFile() {return "/fxml/RaceCompletionScreen.fxml";}

    //local FXML variables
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
    private VBox leaderboardVBox;

    @FXML
    private ScrollPane leaderboardScrollPane;

    @FXML
    private Label DNFLabel;

    private List<RacerStatus> leaderboard;

    /**
     * Initializes the screen with race result data and leaderboard
     */
    public void initialize() {
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        //check if the season is done
        if(getGameEngine().getRacesRemaining() > 0){
            mainMenuButton.setOnAction(event -> mainMenuButtonClicked());
        }
        //get the leaderboard
        GameEngine engine = getGameEngine();
        leaderboard = engine.getLastSortedRacers();
        //error check
        if(leaderboard == null) {
            System.err.println("Leaderboard is null – probably due to DNF. Initializing empty list.");
            leaderboard = new ArrayList<>();
        }
        if (engine.getLastRaceDuration() == -1){
            handleDNF();
        }
        else{
            durationLabel.setText(String.format("%.1f seconds", engine.getLastRaceDuration()));
        }
        //set the labels
        positionLabel.setText(String.valueOf(engine.getLastRacePlacing()));
        numRandomEventsLabel.setText("" + engine.getLastRaceRandomEvents());
        prizeMoneyLabel.setText("$" + engine.getLastRacePrizeMoney());
        populateLeaderboard();
    }

    /**
     * this is used if the player DNFs to change the labels
     */
    private void handleDNF() {
        durationLabel.setText("DNF");
        DNFLabel.setText("The breakdown cost you $20");

        getGameEngine().getPlayer().setBalance(Math.max(getGameEngine().getPlayer().getBalance() - 20, 0));
    }

    /**
     * Populates the leaderboard VBox with the race results.
     */
    private void populateLeaderboard() {
        leaderboardVBox.getChildren().clear();

        Label playerLabel = null;
        //enter the details into the race results
        for (int i = 0; i < leaderboard.size(); i++) {
            RacerStatus racer = leaderboard.get(i);
            Label entry = new Label((i + 1) + ". " + racer.getName());
            //check if the racer is the current player
            if (racer.isPlayer()){
                //hihglight the player
                entry.setStyle(
                        "-fx-font-weight: bold;" +
                                "-fx-text-fill: black;" +
                                "-fx-background-color: gold;" +
                                "-fx-padding: 5px;" +
                                "-fx-background-radius: 4px;"
                );
                playerLabel = entry;
            }
            //add entry
            leaderboardVBox.getChildren().add(entry);

            if(playerLabel != null){
                final Label target = playerLabel;
                //set the deminsions for the scroll pane and labels
                //to focus on the player
                Platform.runLater(() -> {
                    double contentHeight = leaderboardVBox.getHeight();
                    double labelHeight = target.getHeight();
                    double labelY = target.getLayoutY();
                    double scrollY = (labelY + labelHeight / 2 -leaderboardScrollPane.getHeight()/ 2) / (contentHeight - leaderboardScrollPane.getHeight());
                    leaderboardScrollPane.setVvalue(Math.max(0, Math.min(1, scrollY)));
                });
            }
    }}
    /**
     * Handles user navigation when clicking the Main Menu button.
     */
    @FXML
    public void mainMenuButtonClicked() {
        if (getGameEngine().getLastRacePrizeMoney() >= 0) {
            getGameEngine().getPlayer().updateBalance(getGameEngine().getLastRacePrizeMoney());
            getGameEngine().setLastRacePrizeMoney(0);
        }

        if (getGameEngine().getRacesRemaining() > 0){
            getGameEngine().mainMenuScreenWanted();
        }
        else{
            getGameEngine().seasonFinished();
        }
    }
}
