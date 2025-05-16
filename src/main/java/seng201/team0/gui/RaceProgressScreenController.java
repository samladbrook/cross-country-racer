package seng201.team0.gui;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;
import seng201.team0.GameEngine;
import seng201.team0.gui.ScreenController;
import seng201.team0.models.*;
import javafx.scene.control.Button;


import java.util.*;

public class RaceProgressScreenController extends ScreenController {
    public RaceProgressScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    @Override
    protected String getTitle() {return "Race Progress Screen";}

    @Override
    protected String getFxmlFile(){return "/fxml/RaceProgressScreen.fxml";}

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
    private ProgressBar raceProgressBar;

    @FXML
    private ProgressBar fuelProgressBar;

    @FXML
    private Label distanceLeftLabel;

    @FXML
    private Label fuelPercentageLabel;

    @FXML
    private Label currentPlacingLabel;

    @FXML
    private Label raceProgressLabel;

    private List<RacerStatus> racerList;
        

    public void initialize() {
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        racerList = getGameEngine().getRacerList();
            
        startRace();
    }

    private void startRace() {
        //update label to count down
        List<String> countdownValues = List.of("3", "2", "1", "GO!");
        Timeline countdownTimeline = new Timeline();

        for(int i = 0; i < countdownValues.size(); i++) {
            final int index = i;
            KeyFrame keyFrame = new KeyFrame(Duration.seconds(i),
                    event -> raceProgressLabel.setText(countdownValues.get(index)));
            countdownTimeline.getKeyFrames().add(keyFrame);
        }
    }

}