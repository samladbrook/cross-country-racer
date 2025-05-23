package seng201.team0.models;

import com.sun.scenario.effect.impl.sw.java.JSWBlend_EXCLUSIONPeer;

import java.util.*;

public class Car {

    private String name;
    private String speed;
    private int fuelRange;
    private int cost;
    private String description;
    private List<Part> ownedParts;
    private Map<PartType, PartQuality> currentPartQualitys;

    public Car(String name, String speed, int fuelRange, int cost, String description) {
        this.name = name;
        this.speed = speed;
        this.fuelRange = fuelRange;
        this.cost = cost;
        this.description = description;

        this.ownedParts = new ArrayList<>();
        this.currentPartQualitys = new HashMap<>(

        );

        for (PartType partType : PartType.values()) {
            Part part = new Part(partType, PartQuality.OK);
            ownedParts.add(part);
            currentPartQualitys.put(partType, part.getPartQuality());
        }
    }

    public Part checkPartOwnership(Car car, PartType partType, PartQuality quality) {
        for (Part part : ownedParts) {
            if (part.getPartType() == partType && part.getPartQuality() == quality) {
                return part;
            }
        }
        return null;
    }

    public void buyPart(Part part) {
        ownedParts.add(part);
    }

    public void sellPart(Part part) {
        ownedParts.remove(part);
    }

    public List<Part> getOwnedParts() {
        return ownedParts;
    }

    public PartQuality getCurrentSpeed() {
        return currentPartQualitys.get(PartType.TIRES);
    }

    public PartQuality getCurrentHandling() {
        System.out.println("VALUE IS: " + currentPartQualitys.get(PartType.BRAKES).getQualityMeasure());
        return currentPartQualitys.get(PartType.BRAKES);
    }

    public PartQuality getCurrentReliability() {
        return currentPartQualitys.get(PartType.ENGINE);
    }

    public void updateCurrentPart(PartType partType, PartQuality partQuality) {
        currentPartQualitys.put(partType, partQuality);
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

    public double getAdjustedSpeed() {
        return Math.round(Double.parseDouble(speed) * (0.8 + (double) getCurrentSpeed().getQualityMeasure() /10));
    }

    public int getRange() {
        return fuelRange;
    }

    public int getCost() {
        return cost;
    }

    public String getDescription() {return description;}
}
