package seng201.team0.gui;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;
import seng201.team0.GameEngine;
import seng201.team0.models.Car;
import seng201.team0.models.Difficulty;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.*;

public class copyOfRaceSelection {

//    package seng201.team0.gui;
//
//import javafx.animation.KeyFrame;
//import javafx.animation.PauseTransition;
//import javafx.animation.Timeline;
//import javafx.fxml.FXML;
//import javafx.scene.control.Alert;
//import javafx.scene.control.ButtonType;
//import javafx.scene.control.Label;
//import javafx.scene.control.ProgressBar;
//import javafx.util.Duration;
//import seng201.team0.GameEngine;
//import seng201.team0.models.*;
//import javafx.scene.control.Button;
//
//
//import java.util.*;
//
//    public class RaceProgressScreenController extends ScreenController {
//        public RaceProgressScreenController(GameEngine gameEngine) {
//            super(gameEngine);
//        }
//
//        @Override
//        protected String getTitle() {return "Race Progress Screen";}
//
//        @Override
//        protected String getFxmlFile(){return "/fxml/RaceProgressScreen.fxml";}
//
//        //code for menu bar
//        @FXML
//        private Label nameLabel;
//
//        @FXML
//        private Label racesRemainingLabel;
//
//        @FXML
//        private Label seasonLengthLabel;
//
//        @FXML
//        private Label bankBalanceLabel;
//
//        @FXML
//        private ProgressBar raceProgressBar;
//
//        @FXML
//        private ProgressBar fuelProgressBar;
//
//        @FXML
//        private Label distanceLeftLabel;
//
//        @FXML
//        private Label fuelPercentageLabel;
//
//        @FXML
//        private Label currentPlacingLabel;
//        //
//
//        private List<Double> fuelStopList;
//        private Timeline raceTimeline;
//        private double routeDistance; // e.g., 60 km
//        private int fuelStops;        // e.g., 3
//        private double carSpeed;      // e.g., 100 km/h
//        private Route currentRoute;
//        private Race currentRace;
//        private Set<Integer> triggeredStops = new HashSet<>();
//        private Car currentCar;
//        private double playerScore;
//        private List<Double> opponentsScores = new ArrayList<>();
//        private int playerPlacing;
//        private int currentPlacing;
//        private List<Integer> placingTimeline;
//        private int placingStepIndex = 0;
//        private boolean inFuelStop;
//        //
//        private double fuelLevel;
//        private double kmsTravelled = 0.0;
//        private double kmsLeft;
//        private double kmsTravelledOnCurrentTank;
//        private int fuelCapacity;
//        private int ticks;
//
//
//        private double raceDurationSeconds; // computed
//        private double currentProgress = 0.0;
//
//        public void initialize() {
//            updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
//            currentRoute = getGameEngine().getCurrentRoute();
//            currentRace = getGameEngine().getCurrentRace();
//            currentCar = getGameEngine().getPlayer().getCurrentSelectedCar();
//            fuelStops = currentRoute.getFuelStops();
//            playerScore = getGameEngine().getPlayer().getPlayerScore();
//            getOpponentsScores();
//            playerPlacing = getPlayerPlacing();
//            System.out.println("Player got " + playerPlacing);
//            fuelCapacity = currentCar.getRange();
//            fuelLevel = fuelCapacity;
//
//            getRaceTimeDuration();
//            startRace();
//        }
//
//        public void getRaceTimeDuration(){
//            routeDistance = currentRoute.getDistanceKm();
//            fuelStops = currentRoute.getFuelStops();
//            String carSpeedString = getGameEngine().getPlayer().getCurrentSelectedCar().getSpeed();
//            System.out.println(carSpeedString);
//            double carSpeed = Double.parseDouble(carSpeedString);
//            //carSpeed = 1000;
//            raceDurationSeconds = routeDistance / carSpeed * 3600;
//        }
//
//        private void startRace(){
//            System.out.println("Starting Race");
//            raceProgressBar.setProgress(0);
//            currentProgress = 0.0;
//            fuelProgressBar.setProgress(1.0);
//
//            ticks = (int) (raceDurationSeconds / 0.1); // one per 0.1s
//            generatePlacingTimeline(ticks);
//
//            raceTimeline = new Timeline(new KeyFrame(Duration.seconds(0.1), e -> {
//                //System.out.println("Race progress: " + currentProgress);
//                double change = 1 / raceDurationSeconds;
//                currentProgress += change;
//
//                //update kms counter
//                kmsTravelled = currentProgress * routeDistance;
//                kmsLeft = routeDistance - kmsTravelled;
//                distanceLeftLabel.setText(String.format("%.2f", kmsLeft));
//
//                if (!inFuelStop && placingStepIndex < placingTimeline.size() && ticks % 10 == 0) {
//                    currentPlacing = placingTimeline.get(placingStepIndex);
//                    currentPlacingLabel.setText("Placing: " + currentPlacing);
//                    placingStepIndex++;
//                }
//
//                kmsTravelledOnCurrentTank = kmsTravelled;
//
//                fuelLevel = fuelCapacity - kmsTravelledOnCurrentTank;
//                fuelPercentageLabel.setText(String.format("%.2f", (fuelLevel/49*100)));
//                fuelProgressBar.setProgress(fuelLevel/49);
//
//                checkFuelStopTriggers(currentProgress);
//                maybeTriggerRandomEvent();
//                if (currentProgress >= 1.0) {
//                    raceProgressBar.setProgress(1.0);
//                    raceTimeline.stop();
//                    endRace();
//                } else {
//                    raceProgressBar.setProgress(currentProgress);
//                }
//                ticks++;
//            }));
//
//            raceTimeline.setCycleCount(Timeline.INDEFINITE);
//            raceTimeline.play();  // <-- this is what was missing
//        }
//
//        private void maybeTriggerRandomEvent() {
//            //0.07% chance should result in around one every 2-3
//        }
//
//        private void endRace() {
//            System.out.println("Ending Race");
//            playerPlacing = currentPlacing;
//            System.out.println("Player got " + playerPlacing);
//            raceTimeline.stop();
//            PauseTransition pause = new PauseTransition(Duration.seconds(5));
//            pause.setOnFinished(event -> getGameEngine().raceCompletionScreenWanted());
//            pause.play();
//        }
//
//        private int getPlayerPlacing() {
//            List<Double> scores = new ArrayList<>(opponentsScores);
//            scores.add(playerScore);
//
//            scores.sort(Collections.reverseOrder());
//            return scores.indexOf(playerScore) + 1;
//        }
//
//        private List<Double> getOpponentsScores(){
//            Random rand = new Random();
//            double upperBound = 20;
//            double lowerBound = 4;
//
//            //change the upper and lower bound of the random opponents scores depending on
//            //the difficulty
//            if (getGameEngine().getPlayer().getDifficulty() == Difficulty.PRO){
//                upperBound += 7;
//                lowerBound += 6;
//            }
//            for (int i = 0; i < currentRace.getNumOpponents(); i++){
//                double oppScore = rand.nextDouble(lowerBound, upperBound);
//                opponentsScores.add(oppScore);
//            }
//
//            return opponentsScores;
//        }
//
//        private void generatePlacingTimeline(int totalTicks) {
//            placingTimeline = new ArrayList<>();
//            Random rand = new Random();
//
//            int maxOpponents = currentRace.getNumOpponents() + 1;
//            int startPlace = Math.min(playerPlacing + rand.nextInt(5, 20), maxOpponents);
//            currentPlacing = startPlace;
//            for (int i = 0; i < totalTicks; i++){
//                int maxJump;
//                if (currentProgress < 0.5){
//                    maxJump = rand.nextInt(-4, 4);
//                }
////            else if (currentProgress < 0.8){
////                maxJump = rand.nextInt(-3, 3); //smaller jumps near the end of the race
////            }
////            else{
//                else if (currentPlacing > playerPlacing){
//                    maxJump = -1;
//                }
//                else if (currentPlacing < playerPlacing){
//                    maxJump = 1;
//                }
//                else{
//                    maxJump = 0;
//                }
//
//
//                currentPlacing += maxJump;
//
//                currentPlacing = Math.max(1, Math.min(maxOpponents, currentPlacing));
//                placingTimeline.add(currentPlacing);
//            }
//            placingTimeline.set(totalTicks - 1, playerPlacing);
//        }
//
//        private List<Double> fuelStops(){
//            List<Double> stopPoints = new ArrayList<>();
//            int totalStops = currentRoute.getFuelStops();
//
//            for (int i = 1; i <= totalStops; i++) {
//                double point = (double) i / (totalStops + 1);
//                stopPoints.add(point);
//            }
//
//            return stopPoints;
//        }
//
//        private void checkFuelStopTriggers(double currentProgress) {
//            List<Double> stopPoints = fuelStops();
//
//            for (int i = 0; i < stopPoints.size(); i++) {
//                double stopPoint = stopPoints.get(i);
//                if (currentProgress >= stopPoint && !triggeredStops.contains(i)) {
//                    triggeredStops.add(i);
//                    askForFuelStop(i + 1); // stop #1, #2, ...
//                }
//            }
//        }
//
//        private void askForFuelStop(int i) {
//            /// ///need to do
//        }
//
//        private void pauseForFuelStop(int stopNumber) {
//            raceTimeline.pause();
//
//            Alert alert = new Alert(Alert.AlertType.INFORMATION);
//            alert.setTitle("Fuel Stop");
//            alert.setHeaderText("Fuel Stop #" + stopNumber);
//            alert.setContentText("Refueling... Please wait 5 seconds");
//
//            Button okButton = (Button) alert.getDialogPane().lookupButton(ButtonType.OK);
//            okButton.setDisable(true);
//
//            alert.show();
//
//            Timeline enableButtonTimer = new Timeline(new KeyFrame(Duration.seconds(5), e -> {
//                okButton.setDisable(false);
//                alert.setContentText("Refueling complete! Click OK to continue.");
//            }));
//            enableButtonTimer.setCycleCount(1);
//            enableButtonTimer.play();
//
//            alert.setOnHidden(e -> raceTimeline.play());
//        }
//
//    }

}
