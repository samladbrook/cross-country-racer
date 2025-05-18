package seng201.team0.models;

import java.util.Random;

public class RacerStatus {
    private Car car;
    private double totalTime;
    private double progress;
    private double speed;
    private double skillFactor;
    private boolean isPlayer;
    private double timeSinceLastJitter = 0;

    public RacerStatus(Car car, double totalTime, double progress, double speed, boolean isPlayer) {
        this.car = car;
        this.totalTime = totalTime;
        this.progress = progress;
        this.speed = speed;
        this.skillFactor = 0.90 + new Random().nextDouble() * 0.2;
        this.isPlayer = isPlayer;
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
    }
    public void setTotalTime(double totalTime) {
        this.totalTime = totalTime;
    }



    @Override
    public String toString() {
        return car.toString() + " " + totalTime + " " + progress + " " + speed;
    }
}


