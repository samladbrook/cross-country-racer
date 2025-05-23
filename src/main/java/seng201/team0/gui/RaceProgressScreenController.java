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
import seng201.team0.services.RaceSimulationService;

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
    private final RaceSimulationService raceSimulationService = new RaceSimulationService();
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
            Platform.runLater(() -> drawFuelStopMarkers(raceSimulationService.getFuelStopFractions(currentRoute)));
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
                0, 0, playerCar.getAdjustedSpeed(), true));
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
     * This method is used to start the race logic, it starts the countdown sets the starting UI elements to
     * the correct values and then calls the race simulator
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
     * Handles the progression of the player during the race.
     * Updates fuel gauge, speed display, and checks for race completion or out-of-fuel condition.
     */
    private void handlePlayerProgress() {
        //update the fuel guage
        fuelProgressBar.setProgress(racerStatus.getFuelLevel() / racerStatus.getFuelCapacity());
        fuelPercentageLabel.setText(String.format("%.1f%%",
                100 * racerStatus.getFuelLevel() / racerStatus.getFuelCapacity()));
        //update speed var depending if in pit or not
        double targetSpeed = racerStatus.getSpeed() * racerStatus.getSkillFactor();
        if (racerStatus.isInPitStop()) {
            targetSpeed = 0.0;
        }
        //check the speed is at the max
        if (currentDisplayedSpeed < targetSpeed) {
            currentDisplayedSpeed = Math.min(currentDisplayedSpeed + ACCELERATION_RATE, targetSpeed);
        } else if (currentDisplayedSpeed > targetSpeed) {
            currentDisplayedSpeed = Math.max(currentDisplayedSpeed - ACCELERATION_RATE, targetSpeed);
        }
        speedLabel.setText(String.format("%.1f km/h", currentDisplayedSpeed));
        //check if the player is out of fuel
        if (racerStatus.getFuelLevel() <= 0 && !racerStatus.isInPitStop()) {
            eventLabel.setText("You've run out of fuel!");
            eventLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            playerOutOfFuel();
        }
        //check if the player is finished
        if (racerStatus.getProgress() >= 0.99) {
            raceProgressBar.setProgress(1.0);
            raceTimeline.stop();
            int placing = raceSimulationService.getPlacing(racerList, racerStatus);

            eventLabel.setText("Congratulations on finishing the race!");
            eventLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;");
            //have a short delay
            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(event -> {
            //call the race finised method in gameEngine
                raceSimulationService.endRace(currentRace, placing, racerList, getGameEngine(), randomEventCounter, racerStatus);
            });
            //play the pause transition
            pause.play();
        }
    }


    /**
     * Runs the race loop using a Timeline to update racer progress, GUI elements,
     * and trigger periodic events such as random race events and fuel stops.
     */
    private void raceSimulator() {
        //set fuel to full
        fuelProgressBar.setProgress(1.0);
        //start the main race timeline
        //update the race state every 0.05 seconds (20 ticks per second)
        raceTimeline = new Timeline(new KeyFrame(Duration.seconds(0.05), e -> {
            //every 0.05 seconds
            //call function to update racers progress
            //updateRacersProgress();
            raceSimulationService.updateRacersProgress(racerList, currentRoute, racerStatus, tickCount);
            handlePlayerProgress();
            //call the function to update the UI
            updateGUI();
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
     * Triggered when the player clicks the boost button.
     * Temporarily increases the player's speed and starts a cooldown timer.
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
     * Updates the leaderboard display based on the current progress of all racers.
     * Highlights the player's position and centers the view on their name.
     *
     * @param sortedRacers List of racers sorted by race progress and total time.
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
        List<Double> stopPoints = raceSimulationService.getFuelStopFractions(currentRoute);
            //loop through the fuel stops
            for (int i = 0; i < stopPoints.size(); i++) {
                //get the current one
                double stopPoint = stopPoints.get(i);
                //check if the player has reached a fuel stop
                if (currentProgress >= stopPoint && !triggeredStops.contains(i)) {
                    //add fuel stop to the set
                    triggeredStops.add(i);
                    //call the method to fill random opponents
                    raceSimulationService.refuelRandomOpponents(racerList);
                    //call the method to ask the player if they need to fill their car
                    askForFuelStop();
                }
            }
    }

    /**
     * Ask the user through the GUI if they want to stop for fuel
     */
    private void askForFuelStop() {
        //update the UI
        eventLabel.setText("Stop for fuel? (5 second penalty)");
        yesButton.setVisible(true);
        noButton.setVisible(true);
        //set a certain time untill fuel stop is passed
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

    /**
     * Method for if the no button is clicked for the fuelling up
     */
    public void noButtonClicked() {
        //skip the fuel stop
        raceTimeline.play();
        noButton.setVisible(false);
        yesButton.setVisible(false);
        eventLabel.setText("Fuel stop skipped");
    }

    /**
     * This method is used to pause the user if they decidede to stop for fuel
     */
    public void pauseForFuelStop() {
        //refuel the user UI-wise
        racerStatus.setHasRefueled(true);
        racerStatus.setFuelLevel(racerStatus.getFuelCapacity());
        fuelProgressBar.setProgress(1.0);
        fuelPercentageLabel.setText("100.0%");
        //call the penalty and pass 5 seconds and the message
        playerTimePenalty(5.0, "Stopped for fuel");
        updateGUI();
    }

    /**
     * This method is called if the yes button is clicked, and the user
     * does decided to stop for fuel.
     */
    public void yesButtonClicked() {
        //initiate the fuel stop
        pauseForFuelStop();
        noButton.setVisible(false);
        yesButton.setVisible(false);
        eventLabel.setText("Refuelled");
    }

    /**
     * Method for when the player is out of fuel, handle the DNF
     */
    private void playerOutOfFuel(){
        //pause the race as it is over
        raceTimeline.pause();
        //have a small delay for the UI
        Platform.runLater(() -> {
            //Pop up alert to notify them they are out of fuel
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Out of Fuel");
            alert.setHeaderText("Your car is out of fuel");
            alert.setContentText("Unfortunatly your car has run out of fuel");

            ButtonType quitButton = new ButtonType("Quit", ButtonBar.ButtonData.CANCEL_CLOSE);

            alert.getButtonTypes().setAll(quitButton);

            alert.showAndWait();
            //call the method to deal with the player not finishing
            playerNotFinished();
        });
    }

    /**
     * This method is called when the player DNF's since their car has broken down
     * or they have run out of fuel
     */
    private void playerDNF(){
        //pause race
        raceTimeline.pause();
        //run a little later to ensure UI loaded
        Platform.runLater(() -> {
            //show the alert to notify them
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Breakdown");
            alert.setHeaderText("Your car has broken down!");
            alert.setContentText("You can try to fix it or you can quit the race.");

            ButtonType tryFixButton = new ButtonType("Try Fix");
            ButtonType quitButton = new ButtonType("Quit", ButtonBar.ButtonData.CANCEL_CLOSE);

            alert.getButtonTypes().setAll(tryFixButton, quitButton);
            //give them a 20% for the car to be an easy fix
            alert.showAndWait().ifPresent(response -> {
                if (response == tryFixButton) {
                    if(rand.nextDouble() <= 0.2) {
                        //if it is fixed continue the game after 5 second penalty
                        raceTimeline.play();
                        playerTimePenalty(5, "Fix successful! Back in race after 5 second delay.");
                    }
                    else{
                        //otherwise notify they broke down and redirict to the completion page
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
                    //call the player not finished method
                    playerNotFinished();
                }
            });
        });
    }

    /**
     * This method is for when the player is either DNF or out of fuel
     */
    private void playerNotFinished(){
        //set all of the details since they came last
        getGameEngine().setLastRacePlacing(racerList.size());
        //-20 dollars to fix the car
        getGameEngine().setLastRacePrizeMoney(-20);
        getGameEngine().setLastRaceDuration(-1);
        getGameEngine().setLastRaceRandomEvents(1);
        List<RacerStatus> finalSorted = new ArrayList<>(racerList);
        finalSorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));

        getGameEngine().setLastSortedRacers(finalSorted);
        //call the race completion screen
        getGameEngine().raceCompletionScreenWanted();
    }

    /**
     * this method is for when the player hits heacy weather
     * @param multiplier pass the amount the speed should change
     * @param message pass the message of why the speed is cahnged
     */
    private void playerSpeedModifier(double multiplier, String message){
        //change the speed
        double originalSpeed = racerStatus.getSpeed();
        racerStatus.setSpeed(originalSpeed * multiplier);
        //for 8 seconds then change back to the original
        Timeline restore = new Timeline(new KeyFrame(Duration.seconds(8), event -> {
            racerStatus.setSpeed(originalSpeed);
        }));
        //play the timer
        restore.setCycleCount(1);
        restore.play();
    }

    /**
     * This method is used to roll a die and randomly trigger a event if
     * the user is unlucky enough.
     */
    private void maybeTriggerRandomEvent() {
        //check that it is the user
        if (!racerStatus.isPlayer()) return;
        //call the race simulator method to trigger event
        raceSimulationService.maybeTriggerRandomEvent(playerCar).ifPresent(type -> {
            //if event was triggered change the text
            eventLabel.setText(type.getMessage());
            eventLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            //switch to determine what event was picked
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

    /**
     * This method is used when the player gets a penalty, either fueling up or a random
     * event penalty.
     * @param timePenalty pass the value of the penalty
     * @param message pass the message relevant to the penalty
     */
    private void playerTimePenalty(double timePenalty, String message){
        //start the penalty timer
        racerStatus.startPitStopTime(timePenalty);
        updateGUI();
        eventLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        eventLabel.setVisible(true);
        //new timeline for the penalty text
        Timeline countdownTimeline = new Timeline();

        for (int i = 0; i <= (int) timePenalty; i++) {
            final int secondsLeft = (int) (timePenalty - i);
            countdownTimeline.getKeyFrames().add(
                    new KeyFrame(Duration.seconds(i), event -> {
                        //update the text of the penalty duration left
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

    /**
     * this method is used to update the GUI every 0.05 seconds with the updated progress, leaderboard, fuel etc
     */
    private void updateGUI() {
        //update the race progress bar
        raceProgressBar.setProgress(racerStatus.getProgress());
        //sorted the current placings
        List<RacerStatus> sorted = new ArrayList<>(racerList);
        sorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));
        //get the placing and update the labels on the UI
        int placing = raceSimulationService.getPlacing(racerList, racerStatus);
        currentPlacingLabel.setText(String.valueOf(placing) + " / " + String.valueOf(racerList.size()));
        double distanceLeft = (1.0 - racerStatus.getProgress()) * currentRoute.getDistanceKm();
        distanceLeftLabel.setText(String.format("%.2f km", distanceLeft));
        //call the update leader board method with the sorted list
        updateLeaderboard(sorted);
        //get the players placing
        int playerIndex = sorted.indexOf(racerStatus);
        boolean shouldEnableBoost = false;
        //check if they are not in front
        if(playerIndex > 0){
            //set the distance behind gap
            RacerStatus inFront = sorted.get(playerIndex - 1);
            double distanceGap = (inFront.getProgress() - racerStatus.getProgress()) * currentRoute.getDistanceKm();
            shouldEnableBoost = (distanceGap <= 0.05) && !boostOnCooldown;
        }
        boostButton.setDisable(!shouldEnableBoost);
    }

    /**
     * this method is used to draw the fuel stop markers on the progress bar
     * @param fuelStopFractions
     */
    private void drawFuelStopMarkers(List<Double> fuelStopFractions){
        //shift as it wasnt lining up
        final double alignmentOffset = 0.04;
        fuelStopOverlay.getChildren().clear();

        //get the width and height of the progress bar
        double barWidth = raceProgressBar.getWidth();
        double barHeight = raceProgressBar.getHeight();
        //for each fuel stop
        for (double fraction : fuelStopFractions) {
            double xPosition = (fraction + alignmentOffset) * barWidth;
            //add a new line over the progress bar
            Line marker = new Line(xPosition, 0, xPosition, barHeight);
            marker.setStroke(Color.RED);
            marker.setStrokeWidth(2);
            fuelStopOverlay.getChildren().add(marker);
        }

    }

}