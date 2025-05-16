package seng201.team0.models;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Car {

    private String name;
    private String speed;
    private int fuel;
    private int cost;
    private Map<PartType, Part> parts;
    private int range;
//    private List<Boolean> partsList = Arrays.asList(false, false, false);

    public Car(String name , String speed, int fuel, int cost) {
        this.name = name;
        this.speed = speed;
        this.fuel = fuel;
        this.cost = cost;
        this.range = 49;

        this.parts = new EnumMap<>(PartType.class);

        for (PartType type : PartType.values()) {
            parts.put(type, new Part(type));
        }

    }

    public int getRange() {
        return range;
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
    public Part getPart(PartType type) {
        return parts.get(type);
    }

    public PartQuality getHandling() {
        return getPart(PartType.BRAKES).getCurrentQuality();
    }

    public PartQuality getReliability() {
        return getPart(PartType.ENGINE).getCurrentQuality();
    }

    @Override
    public String toString() {
        return name;
    }
}
