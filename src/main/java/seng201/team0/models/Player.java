package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a player in the game, including their cars, balance, difficulty,
 * and performance metrics.
 */
public class Player {

    private String name;
    private int balance;
    private ArrayList<Car> ownedCarsList;
    private Difficulty difficulty;
    private int racesRemaining;
    private Car currentSelectedCar;
    private PartQuality brakeQuality;
    private PartQuality tyreQuality;
    private PartQuality engineQuality;
    private double playerScore;

    /**
     * Constructs a new Player object.
     *
     * @param name the name of the player
     * @param balance the initial balance of the player
     * @param ownedCarsList list of cars the player owns
     * @param difficulty difficulty level selected by the player
     * @param racesRemaining how many races remain in the season
     */
    public Player(String name, int balance, ArrayList<Car> ownedCarsList, Difficulty difficulty, int racesRemaining) {
        this.name = name;
        this.balance = balance;
        this.ownedCarsList = ownedCarsList;
        this.difficulty = difficulty;
        this.racesRemaining = racesRemaining;
        this.currentSelectedCar = ownedCarsList.getFirst();
        this.brakeQuality = currentSelectedCar.getCurrentHandling();
        this.tyreQuality = currentSelectedCar.getCurrentSpeed();
        this.engineQuality = currentSelectedCar.getCurrentReliability();
        this.playerScore = getPlayerScore();
    }

    /**
     * get name
     * @return value
     */
    public String getName() {
        return name;
    }

    /**
     * set balance
     * @param value value
     */
    public void setBalance(int value) {this.balance = value;}

    /**
     * get balance
     * @return value
     */
    public int getBalance() {
        return balance;
    }
    /**
     * Updates the player's balance by a certain amount
     * @param value amount to add
     */
    public void updateBalance(int value) {
        this.balance += value;
    }

    /**
     * chcek if the user can afford the item
     * @param value the value of the item
     * @return true of false
     */
    public boolean canAfford(int value) {
        return balance >= value;
    }

    /**
     * get owned cars
     * @return value
     */
    public List<Car> getOwnedCarsList() {
        return ownedCarsList;
    }

    /**
     * get the amount of cars the user owns
     * @return the length
     */
    public int getNumOwnedCars() {return ownedCarsList.size();}

    /**
     * set current car
     * @param currentSelectedCar value
     */
    public void setCurrentSelectedCar(Car currentSelectedCar) {
        this.currentSelectedCar = currentSelectedCar;
    }

    /**
     * get the currently selected car
     * @return get the first one
     */
    public Car getCurrentSelectedCar() {
        if (ownedCarsList.contains(currentSelectedCar)) {
            return currentSelectedCar;
        }
        return ownedCarsList.getFirst();
    }

    /**
     * work out the players score based on their stats and parts
     * @return the score of the player
     */
    public double getPlayerScore(){
        //currently the part quality of the tyres is not changing the speed
        //speed is divided by 10 to decrease its impact
        //e.g. if speed = 11, reliability = 4, handling = 6
        //score = 8.3
        playerScore = ((Double.parseDouble(currentSelectedCar.getSpeed())/ 10) * 0.5 +
                (double) brakeQuality.getQualityMeasure() * 0.4 +
                (double) engineQuality.getQualityMeasure() * 0.1);
        return playerScore;
    }

    /**
     * add the purchsed car to the list of owned cars
     * @param purchasedCar value
     */
    public void addPurchasedCar(Car purchasedCar) {
        ownedCarsList.add(purchasedCar);
        updateBalance(-purchasedCar.getCost());
    }

    /**
     * remove the current car from owned cars and update balance
     * @param soldCar value
     */
    public void removeSoldCar(Car soldCar) {
        ownedCarsList.remove(soldCar);
        updateBalance(soldCar.getCost());
    }

}