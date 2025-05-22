package seng201.team0.gui;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Line;
import javafx.util.Duration;
import seng201.team0.GameEngine;
import seng201.team0.gui.ScreenController;
import seng201.team0.models.*;
import javafx.scene.paint.Color;
import javafx.scene.layout.VBox;


import java.util.*;
import java.util.List;

public class RaceProgressScreenController extends ScreenController {
    public RaceProgressScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    @Override
    protected String getTitle() {return "Race Progress Screen";}

    @Override
    protected String getFxmlFile(){return "/fxml/raceProgreeBackup.fxml";}//"/fxml/RaceProgressScreen.fxml";}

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

    @FXML
    private Label eventLabel;

    @FXML
    private Button noButton;

    @FXML
    private Button yesButton;

    @FXML
    private VBox leaderboardVBox;

    @FXML
    private ScrollPane leaderboardScrollPane;

    @FXML
    private Button boostButton;

    @FXML
    private Label speedLabel;

    @FXML
    private Label backButton;

    private List<RacerStatus> racerList;
    private int randomEventCounter = 0;
    private Race currentRace;
    private Route currentRoute;
    private List<Double> fuelStopList;
    private Timeline raceTimeline;
    private Car playerCar;
    private RacerStatus racerStatus;
    private double tickCount = 0.0;
    private Set<Integer> triggeredStops = new HashSet<>();
    private int stopNumber;
    private final double BOOST_DURATION = 3.0;
    private boolean boostAvaliable = true;
    private boolean boostOnCooldown = false;
    private double currentDisplayedSpeed = 0.0;
    private final double ACCELERATION_RATE = 2.0;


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
        racerList.removeIf(RacerStatus::isPlayer);
        playerCar = getGameEngine().getPlayer().getCurrentSelectedCar();
        racerList.add(new RacerStatus(getGameEngine().getPlayer().getName(), playerCar,
                0, 0, Double.parseDouble(playerCar.getSpeed()), true));
        racerStatus = racerList.stream()
                .filter(RacerStatus::isPlayer)
                .findFirst()
                .orElse(null);
        updateLeaderboard(racerList);
        startRace();
    }

    private void endRace(int currentPlacing) {
        int prizeMoney = calculatePrizeMoney(currentPlacing);
        //get the final placings
        List<RacerStatus> finalSorted = new ArrayList<>(racerList);
        finalSorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));

        GameEngine engine = getGameEngine();
        engine.setLastSortedRacers(finalSorted);
        engine.setLastRaceDuration(racerStatus.getTotalTime());
        engine.setLastRaceName(currentRace.getName());
        engine.setLastRacePlacing(currentPlacing);
        engine.setLastRacePrizeMoney(prizeMoney);//this needs to be changed
        engine.setLastRaceRandomEvents(randomEventCounter);//also needs to be adjusted

        engine.addPlacing(currentPlacing);

        eventLabel.setText("Congratulations on finishing the race!");
        eventLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;");

        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> {System.out.println("Pause started"); getGameEngine().raceFinished();});
        pause.play();
        }

    private int calculatePrizeMoney(int currentPlacing) {
        return switch (currentPlacing) {
            case 1 -> currentRace.getPrizeMoney();
            case 2 -> (int) (currentRace.getPrizeMoney() * 0.8);
            case 3 -> (int) (currentRace.getPrizeMoney() * 0.6);
            case 4,5,6,7,8,9,10 -> (int) (currentRace.getPrizeMoney() * 0.2);
            default -> (int) (currentRace.getPrizeMoney() * 0.1);
        };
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
        int randomEventCounter = 0;
        fuelProgressBar.setProgress(1.0);
        raceTimeline = new Timeline(new KeyFrame(Duration.seconds(0.05), e -> {
            updateRacersProgress();
            updateGUI(tickCount);
            checkFuelStopTriggers(raceProgressBar.getProgress());
            if(tickCount % 400 == 0) {
                maybeTriggerRandomEvent();
            }

            tickCount++;
        }));
        raceTimeline.setCycleCount(Timeline.INDEFINITE);
        raceTimeline.play();
    }

    @FXML
    private void boostButtonClicked() {
        if (!boostAvaliable) return;

        double originalSpeed = racerStatus.getSpeed();
        racerStatus.setSpeed(originalSpeed * 1.3);

        Timeline endBoost = new Timeline(new KeyFrame(Duration.seconds(BOOST_DURATION), e -> {
            racerStatus.setSpeed(originalSpeed);
        }));

        endBoost.setCycleCount(1);
        endBoost.play();

        boostOnCooldown = true;
        boostButton.setDisable(true);

        Timeline coolDown = new Timeline(new KeyFrame(Duration.seconds(15), e -> {
            boostOnCooldown = false;
        }));
        coolDown.setCycleCount(1);
        coolDown.play();
    }

    //new change
    private void updateLeaderboard(List<RacerStatus> sortedRacers) {
        leaderboardVBox.getChildren().clear();

        Label playerLabel = null;
        int playerIndex = -1;

        for (int i = 0; i < sortedRacers.size(); i++) {
            RacerStatus racer = sortedRacers.get(i);
            if (racer.isPlayer()) {
                playerIndex = i;
                break;
            }
        }

        for (int i = 0; i < sortedRacers.size(); i++) {
            RacerStatus racer = sortedRacers.get(i);
            String labelText = (i + 1) + ". " + racer.getName();

            if (i == playerIndex && i > 0) {
                RacerStatus inFront = sortedRacers.get(i - 1);
                double distanceGap = (inFront.getProgress() - racer.getProgress()) * currentRoute.getDistanceKm();
                labelText += String.format(" (+%.2f km behind)", distanceGap);
            }

            Label entry = new Label(labelText);

            if (racer.isPlayer()) {
                entry.setStyle(
                        "-fx-font-weight: bold;" +
                                "-fx-text-fill: black;" +
                                "-fx-background-color: gold;" +
                                "-fx-padding: 5px;" +
                                "-fx-background-radius: 4px;"
                );
                playerLabel = entry;
            }

            leaderboardVBox.getChildren().add(entry);
        }

        if (playerLabel != null) {
            final Label target = playerLabel;
            Platform.runLater(() -> {
                double contentHeight = leaderboardVBox.getHeight();
                double labelHeight = target.getHeight();
                double labelY = target.getLayoutY();
                double scrollY = (labelY + labelHeight / 2 - leaderboardScrollPane.getHeight()/ 2) / (contentHeight - leaderboardScrollPane.getHeight());
                leaderboardScrollPane.setVvalue(Math.max(0, Math.min(1, scrollY)));
            });
        }

    }

    private void checkFuelStopTriggers(double currentProgress) {
        List<Double> stopPoints = fuelStops();

            for (int i = 0; i < stopPoints.size(); i++) {
                double stopPoint = stopPoints.get(i);
                if (currentProgress >= stopPoint && !triggeredStops.contains(i)) {
                    triggeredStops.add(i);
                    randomRacerFuelled();
                    askForFuelStop(i + 1); // stop #1, #2, ...
                }
            }
    }

    public void randomRacerFuelled(){
        Random rand = new Random();

        for(RacerStatus racerStatus : racerList) {
            if(racerStatus.isPlayer() || racerStatus.hasRefueled()) continue;

            if (rand.nextDouble() < 0.90) {
                racerStatus.startPitStopTime(5.0);
                racerStatus.setFuelLevel(racerStatus.getFuelCapacity());
                racerStatus.setHasRefueled(true);
            }
            else{
                racerStatus.setHasRefueled(true);
            }
        }
    }

    private void askForFuelStop(int i) {
        stopNumber = i;
        eventLabel.setText("Stop for fuel? (5 second penalty)");
        yesButton.setVisible(true);
        noButton.setVisible(true);

        Timeline timeout = new Timeline(new KeyFrame(Duration.seconds(5), e -> {
            if (yesButton.isVisible() || noButton.isVisible()) {
                yesButton.setVisible(false);
                noButton.setVisible(false);
                eventLabel.setText("Missed fuel stop!");
            }
        }));
        timeout.setCycleCount(1);
        timeout.play();
    }

    public void noButtonClicked() {
        raceTimeline.play();
        noButton.setVisible(false);
        yesButton.setVisible(false);
        eventLabel.setText("Fuel stop skipped");
    }

    public void pauseForFuelStop() {
        racerStatus.setHasRefueled(true);
        racerStatus.setFuelLevel(racerStatus.getFuelCapacity());
        fuelProgressBar.setProgress(1.0);
        fuelPercentageLabel.setText("100.0%");

        playerTimePenalty(5.0, "Stopped for fuel");
        updateGUI(tickCount);

    }

    public void yesButtonClicked() {
        pauseForFuelStop();
        noButton.setVisible(false);
        yesButton.setVisible(false);
        eventLabel.setText("Refuelled");
    }

    private void playerDNF(){
        raceTimeline.pause();

        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Breakdown");
            alert.setHeaderText("Your car has broken down!");
            alert.setContentText("You can try to fix it or you can quit the race.");

            ButtonType tryFixButton = new ButtonType("Try Fix");
            ButtonType quitButton = new ButtonType("Quit", ButtonBar.ButtonData.CANCEL_CLOSE);

            alert.getButtonTypes().setAll(tryFixButton, quitButton);

            alert.showAndWait().ifPresent(response -> {
                if (response == tryFixButton) {
                    Random rand = new Random();
                    if(rand.nextDouble() <= 0.8) {
                        raceTimeline.play();
                        playerTimePenalty(5, "Fix successful! Back in race after 5 second delay.");
                    }
                    else{
                        Alert failAlert = new Alert(Alert.AlertType.INFORMATION);
                        failAlert.setTitle("Disqualifed");
                        failAlert.setHeaderText("Repair failed");
                        failAlert.setContentText("You couldn’t fix the issue. You are disqualified.");

                        failAlert.showAndWait();
                        getGameEngine().setLastRacePlacing(racerList.size());
                        getGameEngine().setLastRacePrizeMoney(-20);
                        getGameEngine().setLastRaceDuration(-1);
                        getGameEngine().setLastRaceRandomEvents(1);
                        getGameEngine().raceCompletionScreenWanted();
                    }
                } else{
                    getGameEngine().setLastRacePlacing(racerList.size());
                    getGameEngine().setLastRacePrizeMoney(-20);
                    getGameEngine().setLastRaceDuration(-1);
                    getGameEngine().setLastRaceRandomEvents(1);
                    List<RacerStatus> finalSorted = new ArrayList<>(racerList);
                    finalSorted.sort(Comparator
                            .comparingDouble(RacerStatus::getProgress).reversed()
                            .thenComparingDouble(RacerStatus::getTotalTime));

                    getGameEngine().setLastSortedRacers(finalSorted);
                    getGameEngine().raceCompletionScreenWanted();
                }
            });
        });
    }

    private void playerSpeedModifier(double multiplier, String message){
        double originalSpeed = racerStatus.getSpeed();
        racerStatus.setSpeed(originalSpeed * multiplier);

        Timeline restore = new Timeline(new KeyFrame(Duration.seconds(8), event -> {
            racerStatus.setSpeed(originalSpeed);
        }));
        restore.setCycleCount(1);
        restore.play();
    }

    private void maybeTriggerRandomEvent() {
        if (!racerStatus.isPlayer()) return;

        Random rand = new Random();
        RaceEventType.roll(rand, (double)(playerCar.getCurrentReliability().getQualityMeasure())/10).ifPresent(type -> {
            eventLabel.setText(type.getMessage());
            System.out.println("Label Changed");
            eventLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

            switch (type.getEffect()){
                case DNF -> {
                    System.out.println("DNF triggered");
                    playerDNF();
                    randomEventCounter++;
                }
                case TIME_PENALTY -> {
                    playerTimePenalty(type.getTimePenalty(), type.getMessage());
                    randomEventCounter++;
                }
                case SPEED_MODIFIER -> {
                    playerSpeedModifier(type.getSpeedModifier(), type.getMessage());
                    randomEventCounter++;
                }
            }
        });
    }

    private void playerTimePenalty(double timePenalty, String message){
        racerStatus.startPitStopTime(timePenalty);
        updateGUI(tickCount);

        System.out.println("penalty started");

        eventLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        eventLabel.setVisible(true);

        Timeline countdownTimeline = new Timeline();

        for (int i = 0; i <= (int) timePenalty; i++) {
            final int secondsLeft = (int) (timePenalty - i);
            countdownTimeline.getKeyFrames().add(
                    new KeyFrame(Duration.seconds(i), event -> {
                        if (secondsLeft > 0) {
                            eventLabel.setText(message + "\n(" + secondsLeft + "s left)");
                        } else{
                            eventLabel.setText("Back in the race!");
                        }
                    })
            );
        }

        countdownTimeline.setOnFinished(event -> {
            eventLabel.setText("");
        });

        countdownTimeline.play();
    }

//    private void playerTimePenalty(double timePenalty, String reasonMessage) {
//        racerStatus.startPitStopTime(timePenalty);
//
//        Platform.runLater(() -> {
//            Alert alert = new Alert(Alert.AlertType.INFORMATION);
//            alert.setTitle("Time Penalty");
//            alert.setHeaderText(reasonMessage);
//            alert.setContentText(String.format("Penalty: %.2f", timePenalty));
//
//            //Button okButton = (Button) alert.getDialogPane().lookupButton(ButtonType.OK);
//            //okButton.setDisable(true);
//
//            alert.show();
//
//            //Timeline penaltyTimer = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
//            //    okButton.setDisable(false);
//            //    alert.setContentText("Time penalty in progress, click OK to acknowlege");
//            //}));
//            //penaltyTimer.play();
//            //alert.show();
//        });
//    }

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

        List<RacerStatus> sorted = new ArrayList<>(racerList);
        sorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));

        int placing = getPlacing();
        currentPlacingLabel.setText(String.valueOf(placing) + " / " + String.valueOf(racerList.size()));
        double distanceLeft = (1.0 - racerStatus.getProgress()) * currentRoute.getDistanceKm();
        distanceLeftLabel.setText(String.format("%.2f km", distanceLeft));
        updateLeaderboard(sorted);

        int playerIndex = sorted.indexOf(racerStatus);
        boolean shouldEnableBoost = false;

        if(playerIndex > 0){
            RacerStatus inFront = sorted.get(playerIndex - 1);
            double distanceGap = (inFront.getProgress() - racerStatus.getProgress()) * currentRoute.getDistanceKm();
            shouldEnableBoost = (distanceGap <= 0.05) && !boostOnCooldown;
        }

        boostButton.setDisable(!shouldEnableBoost);
    }

    private void updateRacersProgress(){
        Random random = new Random();
        for (RacerStatus racer : racerList) {
            if (racer.isPlayer()){
                fuelProgressBar.setProgress(racer.getFuelLevel() / racer.getFuelCapacity());
                fuelPercentageLabel.setText(String.format("%.1f%%",
                        100 * racer.getFuelLevel() / racer.getFuelCapacity()));

                double targetSpeed = racer.getSpeed() * racer.getSkillFactor();
                if(racer.isInPitStop()){
                    targetSpeed = 0.0;
                }

                if (currentDisplayedSpeed < targetSpeed){
                    currentDisplayedSpeed = Math.min(currentDisplayedSpeed + ACCELERATION_RATE, targetSpeed);
                } else if (currentDisplayedSpeed > targetSpeed){
                    currentDisplayedSpeed = Math.max(currentDisplayedSpeed - ACCELERATION_RATE, targetSpeed);
                }

                speedLabel.setText(String.format("%.1f km/h", currentDisplayedSpeed));

                if (racer.getFuelLevel() <= 0 && !racer.isInPitStop()){
                    eventLabel.setText("You've run out of fuel!");
                    eventLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                    playerDNF();
                }
            }
            if (racer.isInPitStop()) {
                racer.tickPitStopTime(0.05);
                continue;
            }
            double baseSpeed = racer.getSpeed();
            double effectiveSpeed = (baseSpeed*1.2) * racer.getSkillFactor();
            double smallChange = 0;
            racer.addTimeSinceLastJitter(0.05);

            if (racer.getTimeSinceLastJitter() >= (3 + Math.random() * 5)){
                smallChange = random.nextDouble(-0.005, 0.005);
                racer.resetJitterTimer();
            }
            double kmPerTick = ((effectiveSpeed / 36000.0) + smallChange) * 5;
            racer.consumeFuel(kmPerTick);
            double currentDistance = racer.getProgress() * currentRoute.getDistanceKm();
            currentDistance += kmPerTick;
            if (random.nextDouble() < 0.005) { // 0.5% chance per tick
                kmPerTick *= 0.8; // simulate minor handling error
            }
            if (racer.getFuelLevel() <= 0) {
                racer.setSpeed(0.2); //limp mode
            }

            double newProgress = currentDistance / currentRoute.getDistanceKm();
            newProgress = Math.min(1.0, newProgress);

            racer.setProgress(newProgress);
            racer.setTotalTime(racer.getTotalTime() + 0.1);
            //have to stop at 99% to prevent placing system breaking
            if (racer.isPlayer() && racer.getProgress() >= 0.99) {
                raceProgressBar.setProgress(1.0);
                raceTimeline.stop();
                int placing = getPlacing();
                endRace(placing);
            }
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
        final double alignmentOffset = 0.04; // shift 5% forward (tweak as needed)

        fuelStopOverlay.getChildren().clear();

        double barWidth = raceProgressBar.getWidth();
        double barHeight = raceProgressBar.getHeight();

        for (double fraction : fuelStopFractions) {
            double xPosition = (fraction + alignmentOffset) * barWidth;

            Line marker = new Line(xPosition, 0, xPosition, barHeight);
            marker.setStroke(Color.RED);
            marker.setStrokeWidth(2);

            fuelStopOverlay.getChildren().add(marker);
        }

    }

}