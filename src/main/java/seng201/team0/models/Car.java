package seng201.team0.models;

import com.sun.scenario.effect.impl.sw.java.JSWBlend_EXCLUSIONPeer;

import java.util.*;

/**
 * Represents a car that can be used in the game
 * each car has all the key properties that are needed to race
 */
public class Car {

    private String name;
    private String speed;
    private int fuelRange;
    private int cost;
    private String description;
    private List<Part> ownedParts;
    private Map<PartType, PartQuality> currentPartQualitys;

    /**
     * Constructs a new Car object with defualt vaules
     *
     * @param name the name of the car
     * @param speed the base speed of the car (as a string)
     * @param fuelRange the range of the car based on its fuel capacity
     * @param cost the purchase cost of the car
     * @param description a brief description of the car
     */
    public Car(String name, String speed, int fuelRange, int cost, String description) {
        this.name = name;
        this.speed = speed;
        this.fuelRange = fuelRange;
        this.cost = cost;
        this.description = description;
        this.ownedParts = new ArrayList<>();
        this.currentPartQualitys = new HashMap<>(

        );
        //get the basic parts
        for (PartType partType : PartType.values()) {
            Part part = new Part(partType, PartQuality.OK);
            ownedParts.add(part);
            currentPartQualitys.put(partType, part.getPartQuality());
        }
    }

    /**
     * Checks if the car owns a part with the specified type and qualit
     *
     * @param partType the type of the part to check
     * @param quality the quality of the part to check
     * @return the matching part
     */
    public Part checkPartOwnership(PartType partType, PartQuality quality) {
        for (Part part : ownedParts) {
            if (part.getPartType() == partType && part.getPartQuality() == quality) {
                return part;
            }
        }
        return null;
    }

    /**
     * adds the part to the list
     * @param part value
     */
    public void buyPart(Part part) {
        ownedParts.add(part);
    }

    /**
     * removes the part from the list
     * @param part value
     */
    public void sellPart(Part part) {
        ownedParts.remove(part);
    }

    /**
     * get owned parts
     * @return value
     */
    public List<Part> getOwnedParts() {
        return ownedParts;
    }

    /**
     * get current speed
     * @return current speed
     */
    public PartQuality getCurrentSpeed() {
        return currentPartQualitys.get(PartType.TIRES);
    }

    /**
     * get curret handling
     * @return value
     */
    public PartQuality getCurrentHandling() {
        return currentPartQualitys.get(PartType.BRAKES);
    }

    /**
     * get current reliability
     * @return value
     */
    public PartQuality getCurrentReliability() {
        return currentPartQualitys.get(PartType.ENGINE);
    }

    /**
     * update the qualitity of the curren part
     * @param partType the current part
     * @param partQuality the current part quality
     */
    public void updateCurrentPart(PartType partType, PartQuality partQuality) {
        currentPartQualitys.put(partType, partQuality);
    }

    /**
     * get name
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * set name
     * @param name value
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * get speed
     * @return value
     */
    public String getSpeed() {
        return speed;
    }

    /**
     * set speed
     * @param speed value
     */
    public void setSpeed(String speed) {
        this.speed = speed;
    }

    /**
     * get the altered speed of the car after it has been adjusted depending on the tyres equipped
     * @return the speed value
     */
    public double getAdjustedSpeed() {
        return Math.round(Double.parseDouble(speed) * (0.8 + (double) getCurrentSpeed().getQualityMeasure() /10));
    }

    /**
     * get range
     * @return vsalue
     */
    public int getRange() {
        return fuelRange;
    }

    /**
     * get cost
     * @return value
     */
    public int getCost() {
        return cost;
    }

    /** get description
     *
     * @return value
     */
    public String getDescription() {return description;}
}
