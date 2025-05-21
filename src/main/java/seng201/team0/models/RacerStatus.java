package seng201.team0.models;

import java.util.Random;

public class RacerStatus {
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


    public RacerStatus(String name, Car car, double totalTime, double progress, double speed, boolean isPlayer) {
        this.car = car;
        this.totalTime = totalTime;
        this.progress = progress;
        this.fuelCapacity = car.getRange();
        this.fuelLevel = this.fuelCapacity;
        this.speed = speed; //*10; //remeber to remove
        this.isPlayer = isPlayer;
        this.skillFactor = generateSkillFactor();
        this.name = name;
    }

    private double generateSkillFactor() {
        Random rand = new Random();
        if (isPlayer) {
            //skillFactor = 1.2;
            //System.out.println("CALLED TO GENERATE SKILL FACTOR FOR PLAYER");
            skillFactor = 1.1 + (double) (car.getCurrentHandling().getQualityMeasure()) / 30;
        } else {
            skillFactor = 0.7 + rand.nextDouble(0, 0.3);
        }
        return skillFactor;
    }

    public Car getCar(){
        return car;
    }

    public void startPitStopTime(double durationSeconds) {
        this.pitStopTimeRemaining = durationSeconds;
    }

    public void tickPitStopTime(double deltaSeconds) {
        if(pitStopTimeRemaining > 0) {
            pitStopTimeRemaining = Math.max(0, pitStopTimeRemaining - deltaSeconds);
        }
    }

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

    public void addTimeSinceLastJitter(double time) {
        this.timeSinceLastJitter += time;
    }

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
    public void consumeFuel(double amount) { this.fuelLevel = Math.max(0, fuelLevel - amount); }
    public double getFuelLevel() { return fuelLevel; }
    public void setFuelLevel(double fuelLevel) { this.fuelLevel = fuelLevel; }
    public double getFuelCapacity() { return fuelCapacity; }
    public void setFuelCapacity(double fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
        this.fuelLevel = fuelCapacity; // Optional: auto reset on capacity set
    }




    @Override
    public String toString() {
        return car.toString() + " " + totalTime + " " + progress + " " + speed;
    }
}


