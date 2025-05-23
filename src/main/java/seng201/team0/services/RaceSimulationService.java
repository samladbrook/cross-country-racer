package seng201.team0.services;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.util.Duration;
import seng201.team0.GameEngine;
import seng201.team0.models.*;

import java.util.*;

public class RaceSimulationService {

    private final Random rand = new Random();

    public void updateRacersProgress(List<RacerStatus> racers, Route route, RacerStatus player, double tickCount) {
        for (RacerStatus racer : racers) {
            if (racer.isInPitStop()) {
                racer.tickPitStopTime(0.05);
                continue;
            }

            double baseSpeed = racer.getSpeed();
            double effectiveSpeed = (baseSpeed * 1.2) * racer.getSkillFactor();

            racer.addTimeSinceLastJitter(0.05);
            double jitter = 0.0;

            if(racer.getTimeSinceLastJitter() >= (3 + Math.random() * 5)) {
                jitter = Math.random() * 0.01 - 0.005; // -0.005 to 0.005
                racer.resetJitterTimer();
            }
            double kmPerTick = ((effectiveSpeed / 36000.0) + jitter) * 5;

            racer.consumeFuel(kmPerTick);

            double currentDistance = racer.getProgress() * route.getDistanceKm();
            currentDistance += kmPerTick;

            if (racer.getFuelLevel() <= 0) {
                racer.setSpeed(0.2);
            }

            double newProgress = Math.min(1.0, currentDistance / route.getDistanceKm());
            racer.setProgress(newProgress);
            racer.setTotalTime(racer.getTotalTime() + 0.1);
        }
    }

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

    public int getPlacing(List<RacerStatus> racerList, RacerStatus player) {
        List<RacerStatus> sorted = new ArrayList<>(racerList);
        sorted.sort(Comparator
                .comparingDouble(RacerStatus::getProgress).reversed()
                .thenComparingDouble(RacerStatus::getTotalTime));
/// ///////////////////working from here
        player = sorted.stream().filter(RacerStatus::isPlayer).findFirst().orElse(null);
        int placing = sorted.indexOf(player) + 1; //add player
        return placing;
    }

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

    public List<Double> getFuelStopFractions(Route route) {
        List<Double> stopPoints = new ArrayList<>();
        int totalStops = route.getFuelStops();
        for (int i = 1; i <= totalStops; i++) {
            stopPoints.add((double) i / (totalStops + 1));
        }
        return stopPoints;
    }

    public void refuelRandomOpponents(List<RacerStatus> racers) {
        for (RacerStatus racer : racers) {
            if (racer.isPlayer() || racer.hasRefueled()) continue;
            if (rand.nextDouble() < 0.90) {
                racer.setHasRefueled(true);
                racer.startPitStopTime(5.0);
                racer.setFuelLevel(racer.getFuelCapacity());
            }
        }
    }

    public Optional<RaceEventType> maybeTriggerRandomEvent(Car car) {
        return RaceEventType.roll(rand, (double) (car.getCurrentReliability().getQualityMeasure()) / 10);
    }
}
