package seng201.team0.services;

import seng201.team0.GameEngine;
import seng201.team0.models.*;
import java.util.*;

/**
 * This class runs the main race logic.
 * It updates the racers progress, ends the race, gets players placing and prize money,
 * gets fuel stops, refuels opponents and triggers random events.
 */
public class RaceSimulationService {

    /**
     * contructor
     */
    public RaceSimulationService(){

    }
    private final Random rand = new Random();

    /**
     * This method is the main method regarding the race logic
     * it handles speed updates, jitters to simulate a realistic race,
     * and the distance left in the race
     * @param racers the list of the racers
     * @param route the current route of the race
     */
    public void updateRacersProgress(List<RacerStatus> racers, Route route) {
        //loop through all the racers
        for (RacerStatus racer : racers) {
            //check if the racer is in a pit
            if (racer.isInPitStop()) {
                racer.tickPitStopTime(0.05);
                continue;
            }
            //change the speed dependent on the part type
            double baseSpeed = racer.getSpeed();
            double effectiveSpeed = (baseSpeed * 1.2) * racer.getSkillFactor();
            //update jitter
            racer.addTimeSinceLastJitter(0.05);
            double jitter = 0.0;
            //randomize jitter
            if(racer.getTimeSinceLastJitter() >= (3 + Math.random() * 5)) {
                jitter = Math.random() * 0.01 - 0.005; // -0.005 to 0.005
                racer.resetJitterTimer();
            }
            //get the km per tick value
            double kmPerTick = ((effectiveSpeed / 36000.0) + jitter) * 5;
            //update the racers fuel
            racer.consumeFuel(kmPerTick);

            double currentDistance = racer.getProgress() * route.getDistanceKm();
            currentDistance += kmPerTick;
            //check if racer is out of fuel
            if (racer.getFuelLevel() <= 0) {
                racer.setSpeed(0.2);
            }
            //update progress
            double newProgress = Math.min(1.0, currentDistance / route.getDistanceKm());
            racer.setProgress(newProgress);
            racer.setTotalTime(racer.getTotalTime() + 0.1);
        }
    }

    /**
     * This method is for when the race is finished it handles the ending and passing key values to the game enginne
     * @param currentRace the current race the user is on
     * @param currentPlacing the placing of the user
     * @param racerList the list of racers
     * @param engine the game engine state
     * @param randomEventCounter the number of random events
     * @param player the actual player
     */
    public void endRace(Race currentRace, int currentPlacing, List<RacerStatus> racerList, GameEngine engine, int randomEventCounter, RacerStatus player) {
        //work out the prize money for the position the player finished in
        int prizeMoney = calculatePrizeMoney(currentPlacing, currentRace);
        //set the final placing list
        List<RacerStatus> finalSorted = new ArrayList<>(racerList);
        finalSorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));
            //set the final vairables ready for the Race completion screen

        engine.setLastSortedRacers(finalSorted);
        engine.setLastRaceDuration(player.getTotalTime());
        engine.setLastRaceName(currentRace.getName());
        engine.setLastRacePlacing(currentPlacing);
        engine.setLastRacePrizeMoney(prizeMoney);
        engine.setLastRaceRandomEvents(randomEventCounter);
        //add the placing of the current race to the placings list
        engine.addToTotalEarnings(prizeMoney);
        engine.addPlacing(currentPlacing);
        //initialize the pause for the delay when the race finishes
        engine.raceFinished();
    }

    /**
     * this method is used to figure out the placing the user came from the list
     * @param racerList the list of racers
     * @param player the actual players car
     * @return the placing
     */
    public int getPlacing(List<RacerStatus> racerList, RacerStatus player) {
        //sort the list
        List<RacerStatus> sorted = new ArrayList<>(racerList);
        sorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));
        player = sorted.stream().filter(RacerStatus::isPlayer).findFirst().orElse(null);
        //get the players placing and add one for the index error
        int placing = sorted.indexOf(player) + 1;
        return placing;
    }

    /**
     * this method is used to calculate the prize money based on the placing the player got
     * @param currentPlacing the placing the player got
     * @param currentRace the race the player is on
     * @return the prize money recieved
     */
    public int calculatePrizeMoney(int currentPlacing, Race currentRace) {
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
     * gets the fuel stops and where they should be placed based on how many there are on the route
     * @param route the current route chosen
     * @return the list of the stop point fractions
     */
    public List<Double> getFuelStopFractions(Route route) {
        //calculate the points
        List<Double> stopPoints = new ArrayList<>();
        int totalStops = route.getFuelStops();
        for (int i = 1; i <= totalStops; i++) {
            stopPoints.add((double) i / (totalStops + 1));
        }
        return stopPoints;
    }

    /**
     * this method is used to refuel opponents to ensure they dont run out of fuel
     * and to give the player a slight advantage
     * @param racers the list of racers
     */
    public void refuelRandomOpponents(List<RacerStatus> racers) {
        //loop through the reacers and ensure it isnt the player
        for (RacerStatus racer : racers) {
            if (racer.isPlayer() || racer.hasRefueled()) continue;
            //90% chance of a refuel occuring
            if (rand.nextDouble() < 0.90) {
                racer.setHasRefueled(true);
                racer.startPitStopTime(5.0);
                racer.setFuelLevel(racer.getFuelCapacity());
            }
        }
    }

    /**
     * this method is used when the player should roll the die to get a random event or not
     * @param car valueb
     * @return value
     */
    public Optional<RaceEventType> maybeTriggerRandomEvent(Car car) {
        //call the roll method and pass the propability of the event
        return RaceEventType.roll(rand, (double) (car.getCurrentReliability().getQualityMeasure()) / 10);
    }
}
