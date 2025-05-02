package seng201.team0.models;

import java.util.Arrays;
import java.util.List;

public class Car {

    private String name;
    private String speed;
    private String handling;
    private String reliability;
    private int fuel;
    private int cost;
    private List<Boolean> partsList = Arrays.asList(false, false, false);

    public Car(String name , String speed, String handling, String reliability, int fuel, int cost) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuel = fuel;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSpeed() {
        return speed;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }
    public String getHandling() {
        return handling;
    }
    public void setHandling(String handling) {
        this.handling = handling;
    }
    public String getReliability() {
        return reliability;
    }
    public void setReliability(String reliability) {
        this.reliability = reliability;
    }
    public int getFuel() {
        return fuel;
    }
    public void setFuel(int fuel) {
        this.fuel = fuel;
    }
    public int getCost() {
        return cost;
    }
    public void setCost(int cost) {
        this.cost = cost;
    }
    public List<Boolean> getPartsList() {
        return partsList;
    }
    public void setPartsList(List<Boolean> partsList) {
        this.partsList = partsList;
    }
}
