package seng201.team0.gui;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Line;
import javafx.util.Duration;
import seng201.team0.GameEngine;
import seng201.team0.gui.ScreenController;
import seng201.team0.models.*;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;


import java.util.*;
import java.util.List;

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

    @FXML
    private Pane fuelStopOverlay;

    @FXML
    private StackPane progressStackPane;

    private List<RacerStatus> racerList;
    private Race currentRace;
    private Route currentRoute;
    private List<Double> fuelStopList;
    private Timeline raceTimeline;
    private Car playerCar;
    private RacerStatus racerStatus;
    private double tickCount = 0.0;




    public void initialize() {
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        //set the width and height on the overlay pane to match the progress bar
        fuelStopOverlay.prefWidthProperty().bind(raceProgressBar.widthProperty());
        fuelProgressBar.prefHeightProperty().bind(raceProgressBar.heightProperty());
        progressStackPane.widthProperty().addListener((obs, oldVal, newVal) -> {
            System.out.println("progress stack pane width: " + newVal);
            Platform.runLater(() -> drawFuelStopMarkers(fuelStops()));
        });


        currentRoute = getGameEngine().getCurrentRoute();
        currentRace = getGameEngine().getCurrentRace();
        racerList = getGameEngine().getRacerList();
        playerCar = getGameEngine().getPlayer().getCurrentSelectedCar();
        racerList.add(new RacerStatus(playerCar,
                0, 0, Double.parseDouble(playerCar.getSpeed()), true));
        racerStatus = racerList.stream()
                .filter(RacerStatus::isPlayer)
                .findFirst()
                .orElse(null);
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

        countdownTimeline.setOnFinished(event -> {
            raceProgressLabel.setText("GO!");
            PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
            pause.setOnFinished(e -> {
                raceProgressLabel.setText("Race in Progress!!");
                raceSimulator();
            });
            pause.play();
        });
        
        countdownTimeline.play();
    }

    private void raceSimulator() {
        raceTimeline = new Timeline(new KeyFrame(Duration.seconds(0.05), e -> {
            updateRacersProgress();
            updateGUI(tickCount);
            tickCount++;
        }));
        raceTimeline.setCycleCount(Timeline.INDEFINITE);
        raceTimeline.play();
    }

    private int getPlacing(){
        List<RacerStatus> sorted = new ArrayList<>(racerList);
        sorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));
/// ///////////////////working from here
        racerStatus = sorted.stream().filter(RacerStatus::isPlayer).findFirst().orElse(null);
        int placing = sorted.indexOf(racerStatus) + 1; //add player
        return placing;
    }

    private void updateGUI(double tickCount) {
        raceProgressBar.setProgress(racerStatus.getProgress());

        int placing = getPlacing();
        currentPlacingLabel.setText(String.valueOf(placing) + " / " + String.valueOf(racerList.size()));
        double distanceLeft = (1.0 - racerStatus.getProgress()) * currentRoute.getDistanceKm();
        distanceLeftLabel.setText(String.format("%.2f km", distanceLeft));


        System.out.println(racerStatus.toString());
    }

    private void updateRacersProgress(){
        Random random = new Random();
        for (RacerStatus racer : racerList) {
            double baseSpeed = racer.getSpeed();
            double effectiveSpeed = baseSpeed * racer.getSkillFactor();
            double smallChange = 0;
            racer.addTimeSinceLastJitter(0.1);

            if (racer.getTimeSinceLastJitter() >= (3 + Math.random() * 5)){
                smallChange = random.nextDouble(-0.005, 0.005);
                racer.resetJitterTimer();
            }
            double kmPerTick = ((effectiveSpeed / 36000.0) + smallChange) * 5;
            double currentDistance = racer.getProgress() * currentRoute.getDistanceKm();
            currentDistance += kmPerTick;
            if (random.nextDouble() < 0.005) { // 0.5% chance per tick
                kmPerTick *= 0.8; // simulate minor handling error
            }

            double newProgress = currentDistance / currentRoute.getDistanceKm();
            newProgress = Math.min(1.0, newProgress);

            racer.setProgress(newProgress);
            racer.setTotalTime(racer.getTotalTime() + 0.1);
        }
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


    private void drawFuelStopMarkers(List<Double> fuelStopFractions){
        fuelStopOverlay.getChildren().clear();

        double barWidth = raceProgressBar.getWidth();
        double barHeight = raceProgressBar.getHeight();

        for (double fraction : fuelStopFractions) {
            double xPosition = fraction * barWidth;

            Line marker = new Line(xPosition, 0, xPosition, barHeight);
            marker.setStroke(Color.RED);
            marker.setStrokeWidth(2);

            fuelStopOverlay.getChildren().add(marker);
        }

    }

}