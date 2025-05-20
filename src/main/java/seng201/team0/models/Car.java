package seng201.team0.models;

import com.sun.scenario.effect.impl.sw.java.JSWBlend_EXCLUSIONPeer;

import java.util.*;

public class Car {

    private String name;
    private String speed;
    private int fuel;
    private int cost;
    private List<Part> ownedParts;
    private int range;
    private Map<PartType, PartQuality> currentPartQualitys;

    public Car(String name , String speed, int fuel, int cost) {
        this.name = name;
        this.speed = speed;
        this.fuel = fuel;
        this.cost = cost;
        this.range = 49;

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
        System.out.println("VALUE IS: " +currentPartQualitys.get(PartType.BRAKES).getQualityMeasure());
        return currentPartQualitys.get(PartType.BRAKES);
    }

    public PartQuality getCurrentReliability() {
        return currentPartQualitys.get(PartType.ENGINE);
    }

    public void updateCurrentPart(PartType partType, PartQuality partQuality) {
        currentPartQualitys.put(partType, partQuality);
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
//    public Part getPart(PartType type) {
//        return parts.get(type);
//    }
//
//    public PartQuality getHandling() {
//        return getPart(PartType.BRAKES).getCurrentQuality();
//    }
//
//    public PartQuality getReliability() {
//        return getPart(PartType.ENGINE).getCurrentQuality();
//    }
//
//    public void addPartQuality(PartType partType, PartQuality partQuality) {
//        List<PartQuality> currentQualitys = ownedParts.get(partType);
//        currentQualitys.add(partQuality);
//        ownedParts.put(partType, currentQualitys);
//        System.out.println(ownedParts);
//    }
//
//    public List<PartQuality> getQualitys(PartType partType) {
//        return ownedParts.get(partType);
//    }

//    @Override
//    public String toString() {
//        return name;
//    }
}
