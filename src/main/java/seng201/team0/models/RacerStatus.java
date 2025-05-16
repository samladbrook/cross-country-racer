package seng201.team0.models;

public class RacerStatus {
    Car car;
    double totalTime;
    double progress;
    double speed;
    boolean isPlayer = false;

    public RacerStatus(Car car, double totalTime, double progress, double speed) {
        this.car = car;
        this.totalTime = totalTime;
        this.progress = progress;
        this.speed = speed;
    }

    @Override
    public String toString() {
        return car.toString() + " " + totalTime + " " + progress + " " + speed;
    }
}


