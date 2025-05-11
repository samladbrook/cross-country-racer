package seng201.team0.models;

import java.util.List;

import seng201.team0.gui.ScreenController;

public class Player {

    private String name;
    private int balance;
    private List<Car> ownedCarsList;
    private Difficulty difficulty;
    private int racesRemaining;

    public Player(String name, int balance, List<Car> ownedCarsList, Difficulty difficulty, int racesRemaining) {
        this.name = name;
        this.balance = balance;
        this.ownedCarsList = ownedCarsList;
        this.difficulty = difficulty;
        this.racesRemaining = racesRemaining;
    }

    public String getName() {
        return name;
    }
    public int getBalance() {
        return balance;
    }
    public void updateBalance(int value) {
        this.balance += value;
        System.out.println("New Balence: " + this.balance);
    }
    public List<Car> getOwnedCarsList() {
        return ownedCarsList;
    }
    public int getNumOwnedCars() {return ownedCarsList.size();}
    public Difficulty getDifficulty() {
        return difficulty;
    }
    public int getRacesRemaining() {
        return racesRemaining;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public void addPurchasedCar(List<Car> defaultCarsList, int carIndex) {
        Car purchasedCar = defaultCarsList.get(carIndex);
        ownedCarsList.add(purchasedCar);
        updateBalance(-purchasedCar.getCost());
    }

    public void removeSoldCar(List<Car> defaultCarsList, int carIndex) {
        Car soldCar = defaultCarsList.get(carIndex);
        ownedCarsList.remove(soldCar);
        updateBalance(soldCar.getCost());
    }

}