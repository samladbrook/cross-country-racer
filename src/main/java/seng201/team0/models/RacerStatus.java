package seng201.team0.models;

import java.util.Random;

/**
 * Represents the current status of a racer in a race, including progress,
 * fuel, skill, and whether they are the player or opponent
 */
public class RacerStatus {
    //declare the local variables
    private Car car;
    private double totalTime;
    private double progress;
    private double speed;
    private double fuelLevel;
    private double fuelCapacity;
    private double skillFactor;
    private boolean isPlayer;
    private double timeSinceLastJitter = 0;
    private boolean hasRefueled = false;
    private String name;
    private double pitStopTimeRemaining = 0.0;

    /**
     * Constructs a RacerStatus with initial values.
     *
     * @param name the name of the racer
     * @param car the car being used
     * @param totalTime the time elapsed in the race
     * @param progress the progress in the race (0.0 - 1.0)
     * @param speed the initial speed of the racer
     * @param isPlayer true if this racer is the player
     */
    public RacerStatus(String name, Car car, double totalTime, double progress, double speed, boolean isPlayer) {
        this.car = car;
        this.totalTime = totalTime;
        this.progress = progress;
        this.fuelCapacity = car.getRange();
        this.fuelLevel = this.fuelCapacity;
        this.speed = speed;
        this.isPlayer = isPlayer;
        this.skillFactor = generateSkillFactor();
        this.name = name;
    }
    /**
     * Generates the skill factor based on whether the racer is a player or AI.
     * @return a double representing the skill factor multiplier
     */
    private double generateSkillFactor() {
        Random rand = new Random();
        if (isPlayer) {
            skillFactor = 1.1 + (double) (car.getCurrentHandling().getQualityMeasure()) / 30;
        } else {
            skillFactor = 0.6 + rand.nextDouble(0, 0.3);
        }
        return skillFactor;
    }

    /**
     * get the curreetn car
     * @return car
     */
    public Car getCar(){
        return car;
    }

    /**
     * Starts a pit stop for a set duration in seconds
     *
     * @param durationSeconds the length of the pit stop
     */
    public void startPitStopTime(double durationSeconds) {
        this.pitStopTimeRemaining = durationSeconds;
    }

    /**
     * Reduces remaining pit stop time by a given value
     *
     * @param deltaSeconds the amount of time to subtract
     */
    public void tickPitStopTime(double deltaSeconds) {
        if(pitStopTimeRemaining > 0) {
            pitStopTimeRemaining = Math.max(0, pitStopTimeRemaining - deltaSeconds);
        }
    }
    /**
     * Checks whether the racer is currently in a pit stop
     *
     * @return true if in a pit stop
     */
    public boolean isInPitStop(){
        return pitStopTimeRemaining > 0;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public boolean hasRefueled() {
        return hasRefueled;
    }

    public void setHasRefueled(boolean hasRefueled) {
        this.hasRefueled = hasRefueled;
    }

    public double getTimeSinceLastJitter() {
        return timeSinceLastJitter;
    }
    /**
     * Adds time to the jitter timer
     *
     * @param time the time to add
     */
    public void addTimeSinceLastJitter(double time) {
        this.timeSinceLastJitter += time;
    }
    /**
     * Resets the jitter timer
     */
    public void resetJitterTimer() {
        this.timeSinceLastJitter = 0;
    }

    public double getSkillFactor(){
        return skillFactor;
    }

    public boolean isPlayer() {
        return isPlayer;
    }

    public double getProgress() {
        return progress;
    }
    public double getSpeed() {
        return speed;
    }
    public double getTotalTime() {
        return totalTime;
    }
    public void setProgress(double progress) {
        this.progress = progress;
    }
    public void setSpeed(double speed) {
        this.speed = speed;
        this.car.setSpeed(String.valueOf(speed));
    }
    public void setTotalTime(double totalTime) {
        this.totalTime = totalTime;
    }
    /**
     * Consumes a given amount of fuel
     *
     * @param amount the amount of fuel to consume
     */
    public void consumeFuel(double amount) {
        this.fuelLevel = Math.max(0, fuelLevel - amount);
    }

    public double getFuelLevel() { return fuelLevel; }

    public void setFuelLevel(double fuelLevel) { this.fuelLevel = fuelLevel; }

    public double getFuelCapacity() { return fuelCapacity; }

    @Override
    public String toString() {
        return car.toString() + " " + totalTime + " " + progress + " " + speed;
    }
}


