package seng201.team0.gui;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.util.Duration;
import seng201.team0.GameEngine;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.Route;
import javafx.scene.control.Button;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    //

    private List<Double> fuelStopList;
    private Timeline raceTimeline;
    private double routeDistance; // e.g., 60 km
    private int fuelStops;        // e.g., 3
    private double carSpeed;      // e.g., 100 km/h
    private Route currentRoute;
    private Race currentRace;
    private Set<Integer> triggeredStops = new HashSet<>();
    private Car currentCar;

    private double raceDurationSeconds; // computed
    private double currentProgress = 0.0;

    public void initialize() {
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        currentRoute = getGameEngine().getCurrentRoute();
        currentRace = getGameEngine().getCurrentRace();
        currentCar = getGameEngine().getPlayer().getCurrentSelectedCar();
        fuelStops = currentRoute.getFuelStops();
        getRaceTimeDuration();
        startRace();
    }

    public void getRaceTimeDuration(){
        routeDistance = currentRoute.getDistanceKm();
        fuelStops = currentRoute.getFuelStops();
        String carSpeedString = getGameEngine().getPlayer().getCurrentSelectedCar().getSpeed();
        System.out.println(carSpeedString);
        //double carSpeed = Double.parseDouble(carSpeedString);
        carSpeed = 1000;
        raceDurationSeconds = routeDistance / carSpeed * 3600;
    }

    private void startRace(){
        System.out.println("Starting Race");
        raceProgressBar.setProgress(0);
        currentProgress = 0.0;

        raceTimeline = new Timeline(new KeyFrame(Duration.seconds(0.1), e -> {
            System.out.println("Race progress: " + currentProgress);
            double change = 1 / raceDurationSeconds;
            currentProgress += change;

            checkFuelStopTriggers(currentProgress);
            maybeTriggerRandomEvent();
            if (currentProgress >= 1.0) {
                raceProgressBar.setProgress(1.0);
                raceTimeline.stop();
                endRace();
            } else {
                raceProgressBar.setProgress(currentProgress);
            }
        }));

        raceTimeline.setCycleCount(Timeline.INDEFINITE);
        raceTimeline.play();  // <-- this is what was missing
    }

    private void maybeTriggerRandomEvent() {
        //0.07% chance should result in around one every 2-3
    }

    private void endRace() {
        System.out.println("Ending Race");
        raceTimeline.stop();
        PauseTransition pause = new PauseTransition(Duration.seconds(5));
        pause.setOnFinished(event -> getGameEngine().raceCompletionScreenWanted());
        pause.play();
    }

    private double getPlayerScore(){
        //(Double.parseDouble(currentCar.getSpeed()) * 0.5 + currentCar.getHandling())
        return 0.0;
    }

    private List<Double> fuelStops(){
        List<Double> stopPoints = new ArrayList<>();
        int totalStops = currentRoute.getFuelStops();

        for (int i = 1; i <= totalStops; i++) {
            double point = (double) i / (totalStops + 1);
            stopPoints.add(point);
        }

        return stopPoints;
    }

    private void checkFuelStopTriggers(double currentProgress) {
        List<Double> stopPoints = fuelStops();

        for (int i = 0; i < stopPoints.size(); i++) {
            double stopPoint = stopPoints.get(i);
            if (currentProgress >= stopPoint && !triggeredStops.contains(i)) {
                triggeredStops.add(i);
                pauseForFuelStop(i + 1); // stop #1, #2, ...
            }
        }
    }

    private void pauseForFuelStop(int stopNumber) {
        raceTimeline.pause();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fuel Stop");
        alert.setHeaderText("Fuel Stop #" + stopNumber);
        alert.setContentText("Refueling... Please wait 5 seconds");

        Button okButton = (Button) alert.getDialogPane().lookupButton(ButtonType.OK);
        okButton.setDisable(true);

        alert.show();

        Timeline enableButtonTimer = new Timeline(new KeyFrame(Duration.seconds(5), e -> {
            okButton.setDisable(false);
            alert.setContentText("Refueling complete! Click OK to continue.");
        }));
        enableButtonTimer.setCycleCount(1);
        enableButtonTimer.play();

        alert.setOnHidden(e -> raceTimeline.play());
    }

}
