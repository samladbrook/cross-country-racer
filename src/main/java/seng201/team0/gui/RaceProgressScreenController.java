package seng201.team0.gui;

//Relevant import statements
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Line;
import javafx.util.Duration;
import seng201.team0.GameEngine;
import seng201.team0.models.*;
import javafx.scene.paint.Color;
import javafx.scene.layout.VBox;
import java.util.*;
import java.util.List;


/**
 * Main class
 * extends ScreenController
 */
public class RaceProgressScreenController extends ScreenController {
    /**
     * Creates a new controller for the Race Progress Screen
     * @param gameEngine the game engine instance for accessing game state
     */
    public RaceProgressScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    //Abstract methods from ScreenController
    @Override
    protected String getTitle() {return "Race Progress Screen";}

    @Override
    protected String getFxmlFile(){return "/fxml/raceProgreeBackup.fxml";}//"/fxml/RaceProgressScreen.fxml";}

    //Declaring the FXML variables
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

    //Declaring base private variables for the opperation of the screen
    private List<RacerStatus> racerList;
    private int randomEventCounter = 0;
    private Race currentRace;
    private Route currentRoute;
    private Timeline raceTimeline;
    private Car playerCar;
    private RacerStatus racerStatus;
    private double tickCount = 0.0;
    private Set<Integer> triggeredStops = new HashSet<>();
    private final double BOOST_DURATION = 3.0;
    private boolean boostAvaliable = true;
    private boolean boostOnCooldown = false;
    private double currentDisplayedSpeed = 0.0;
    private final double ACCELERATION_RATE = 6.0;
    private Random rand = new Random();


    /**
     * Initializes the screen, sets base variables and starts the race simulator
     */
    public void initialize() {
        //Initialize the menu bar
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        //set the deminsions for the overlay over the race progress bar for the fuel stops
        fuelStopOverlay.prefWidthProperty().bind(raceProgressBar.widthProperty());
        fuelProgressBar.prefHeightProperty().bind(raceProgressBar.heightProperty());
        progressStackPane.widthProperty().addListener((obs, oldVal, newVal) -> {
            System.out.println("progress stack pane width: " + newVal);
            //once its safe to update the UI, draw the fuel stop markers
            Platform.runLater(() -> drawFuelStopMarkers(fuelStops()));
        });
        //set the current route and race
        currentRoute = getGameEngine().getCurrentRoute();
        currentRace = getGameEngine().getCurrentRace();
        //get the list of racers
        racerList = getGameEngine().getRacerList();
        //remove the player from a previous list
        racerList.removeIf(RacerStatus::isPlayer);
        playerCar = getGameEngine().getPlayer().getCurrentSelectedCar();
        //initialize a new racer for the player and add to the list
        racerList.add(new RacerStatus(getGameEngine().getPlayer().getName(), playerCar,
                0, 0, Double.parseDouble(playerCar.getSpeed()) * (0.8 + (double) playerCar.getCurrentSpeed().getQualityMeasure()/10), true));
        //set the players racers to a vairable
        racerStatus = racerList.stream()
                .filter(RacerStatus::isPlayer)
                .findFirst()
                .orElse(null);
        System.out.println(racerStatus.getFuelCapacity());
        //shuffle the start order
        Collections.shuffle(racerList);
        //update the leader board with the racers
        updateLeaderboard(racerList);
        //start the race
        startRace();
    }

    /**
     * Function for handling when a race is finished
     * @param currentPlacing the final placing of the player
     */
    private void endRace(int currentPlacing) {
        //work out the prize money for the position the player finished in
        int prizeMoney = calculatePrizeMoney(currentPlacing);
        //set the final placing list
        List<RacerStatus> finalSorted = new ArrayList<>(racerList);
        finalSorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));

        //set the final vairables ready for the Race completion screen
        GameEngine engine = getGameEngine();
        engine.setLastSortedRacers(finalSorted);
        engine.setLastRaceDuration(racerStatus.getTotalTime());
        engine.setLastRaceName(currentRace.getName());
        engine.setLastRacePlacing(currentPlacing);
        engine.setLastRacePrizeMoney(prizeMoney);
        engine.setLastRaceRandomEvents(randomEventCounter);
        //add the placing of the current race to the placings list
        engine.addPlacing(currentPlacing);
        //update the event label
        eventLabel.setText("Congratulations on finishing the race!");
        eventLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;");
        //initialize the pause for the delay when the race finishes
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> {
            //call the race finised method in gameEngine
            getGameEngine().raceFinished();});
        //play the pause transition
        pause.play();
        }

    /**
     * This method is used to calculate the prize money the player earned depending on where they finished
      * @param currentPlacing the final placing of the player
     * @return the prizemoney
     */
    private int calculatePrizeMoney(int currentPlacing) {
        //use a switch to handle what prize money is awarded depending on where the player came
        return switch (currentPlacing) {
            case 1 -> currentRace.getPrizeMoney();
            case 2 -> (int) (currentRace.getPrizeMoney() * 0.8);
            case 3 -> (int) (currentRace.getPrizeMoney() * 0.6);
            case 4,5,6,7,8,9,10 -> (int) (currentRace.getPrizeMoney() * 0.2);
            //participation prize to ensure the game stays intresting if the user isnt doing very well
            default -> (int) (currentRace.getPrizeMoney() * 0.1);
        };
    }

    /**
     * This method is used to start the race logic
     */
    private void startRace() {
        //set the list of the countdown values for the key frame
        List<String> countdownValues = List.of("3", "2", "1", "GO!");
        //declare the new timeline for countdown
        Timeline countdownTimeline = new Timeline();
        for(int i = 0; i < countdownValues.size(); i++) {
            final int index = i;
            //update the race label to the countdown value
            KeyFrame keyFrame = new KeyFrame(Duration.seconds(i),
                    event -> raceProgressLabel.setText(countdownValues.get(index)));
            countdownTimeline.getKeyFrames().add(keyFrame);
        }
        //when the countdown is finished
        countdownTimeline.setOnFinished(event -> {
            //set the text to 'GO'
            raceProgressLabel.setText("GO!");
            //initialize a small delay
            PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
            pause.setOnFinished(e -> {
                //call the race simulator to start the race
                raceProgressLabel.setText("Race in Progress!!");
                raceSimulator();
            });
            //play the pause transition
            pause.play();
        });
        //play the countdown timeline
        countdownTimeline.play();
    }

    /**
     * the race simulator is used to set all race variables and start the race
     */
    private void raceSimulator() {
        //set fuel to full
        fuelProgressBar.setProgress(1.0);
        //start the main race timeline
        //update the race state every 0.05 seconds (20 ticks per second)
        raceTimeline = new Timeline(new KeyFrame(Duration.seconds(0.05), e -> {
            //every 0.05 seconds
            //call function to update racers progress
            updateRacersProgress();
            //call the function to update the UI
            updateGUI(tickCount);
            //check if the player has reached a fuel stop
            checkFuelStopTriggers(raceProgressBar.getProgress());
            //every 20 seconds call the function to have a chance at calling a random event
            if(tickCount % 400 == 0) {
                maybeTriggerRandomEvent();
            }
            //increment the tick count
            tickCount++;
        }));
        //loop forever untill told to stop
        raceTimeline.setCycleCount(Timeline.INDEFINITE);
        //play the race timeline
        raceTimeline.play();
    }

    /**
     * FXML method for when the boost button is clicked
     */
    @FXML
    private void boostButtonClicked() {
        //check if the boost is allowed to happen
        if (!boostAvaliable) return;
        //get the current speed
        double originalSpeed = racerStatus.getSpeed();
        //increase the speed by 30% when the boost is active
        racerStatus.setSpeed(originalSpeed * 1.3);
        //initialize the timeline for timing the duratio of the boost
        Timeline endBoost = new Timeline(new KeyFrame(Duration.seconds(BOOST_DURATION), e -> {
            //change the speed back to normal
            racerStatus.setSpeed(originalSpeed);
        }));
        //only loop once
        endBoost.setCycleCount(1);
        //play the timeline
        endBoost.play();
        //set boost boolean
        boostOnCooldown = true;
        //make the boost button unable to be clicked
        boostButton.setDisable(true);

        //initialize and start the timeline for the boost cooldown
        Timeline coolDown = new Timeline(new KeyFrame(Duration.seconds(15), e -> {
            boostOnCooldown = false;
        }));
        coolDown.setCycleCount(1);
        //play the timeline
        coolDown.play();
    }

    /**
     * Method for updating the leader board
     * @param sortedRacers pass the sorted and updated leaderboard list
     */
    private void updateLeaderboard(List<RacerStatus> sortedRacers) {
        //clear the leaderboard of previous entries
        leaderboardVBox.getChildren().clear();
        //set local variables
        Label playerLabel = null;
        //loop through the leader board list
        for (int i = 0; i < sortedRacers.size(); i++) {
            //set local racer
            RacerStatus racer = sortedRacers.get(i);
            //set label for current racer
            String labelText = (i + 1) + ". " + racer.getName();
            //check if the current racer is the player
            if (racer.isPlayer()) {
                //if the racer is not in front
                if (i > 0) {
                    //get the racer in front of the player
                    RacerStatus inFront = sortedRacers.get(i - 1);
                    //get the distance the player is behind the racer in front
                    double distanceGap = (inFront.getProgress() - racer.getProgress()) * currentRoute.getDistanceKm();
                    //add the distance behind text to the label
                    labelText += String.format(" (+%.2f km behind)", distanceGap);
                }
                //declare the new label since its the player
                playerLabel = new Label(labelText);
                //highlight the player label to make it more visible
                playerLabel.setStyle(
                        "-fx-font-weight: bold;" +
                                "-fx-text-fill: black;" +
                                "-fx-background-color: gold;" +
                                "-fx-padding: 5px;" +
                                "-fx-background-radius: 4px;"
                );
                //add the player label to the leaderboard
                leaderboardVBox.getChildren().add(playerLabel);
                final Label target = playerLabel;

                //run when safe to update UI
                //make sure the UI leaderboard focuses on the player
                Platform.runLater(() -> {
                    double contentHeight = leaderboardVBox.getHeight();
                    double labelHeight = target.getHeight();
                    double labelY = target.getLayoutY();
                    double scrollY = (labelY + labelHeight / 2 - leaderboardScrollPane.getHeight() / 2) /
                            (contentHeight - leaderboardScrollPane.getHeight());
                    leaderboardScrollPane.setVvalue(Math.max(0, Math.min(1, scrollY)));
                });
                // if the label is not for the player, add the label
            } else {
                leaderboardVBox.getChildren().add(new Label(labelText));
            }
        }}

    /**
     * Method for checking wheather the user has reach a fuel stop
     * @param currentProgress pass the players current progress through the race
     */
    private void checkFuelStopTriggers(double currentProgress) {
        //get the list of the fuel stops
        List<Double> stopPoints = fuelStops();
            //loop through the fuel stops
            for (int i = 0; i < stopPoints.size(); i++) {
                //get the current one
                double stopPoint = stopPoints.get(i);
                //check if the player has reached a fuel stop
                if (currentProgress >= stopPoint && !triggeredStops.contains(i)) {
                    //add fuel stop to the set
                    triggeredStops.add(i);
                    //call the method to fill random opponents
                    randomRacerFuelled();
                    //call the method to ask the player if they need to fill their car
                    askForFuelStop();
                }
            }
    }

    /**
     * Method to ensure opponents stop for fuel sometimes
     */
    public void randomRacerFuelled(){
        //loop through all the racers in the race
        for(RacerStatus racerStatus : racerList) {
            //ensure the racer isnt a player nor have they refuelled yet
            if(racerStatus.isPlayer() || racerStatus.hasRefueled()) continue;
            //give the racers a 90% of refuelling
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

    private void askForFuelStop() {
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

    private void playerOutOfFuel(){
        raceTimeline.pause();

        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Out of Fuel");
            alert.setHeaderText("Your car is out of fuel");
            alert.setContentText("Unfortunatly your car has run out of fuel");

            ButtonType quitButton = new ButtonType("Quit", ButtonBar.ButtonData.CANCEL_CLOSE);

            alert.getButtonTypes().setAll(quitButton);

            alert.showAndWait();

            playerNotFinished();
        });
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
                    if(rand.nextDouble() <= 0.2) {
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
                    playerNotFinished();
                }
            });
        });
    }

    private void playerNotFinished(){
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
                    playerOutOfFuel();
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
                smallChange = rand.nextDouble(-0.005, 0.005);
                racer.resetJitterTimer();
            }
            double kmPerTick = ((effectiveSpeed / 36000.0) + smallChange) * 5;
            racer.consumeFuel(kmPerTick);
            double currentDistance = racer.getProgress() * currentRoute.getDistanceKm();
            currentDistance += kmPerTick;
            if (rand.nextDouble() < 0.005) { // 0.5% chance per tick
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