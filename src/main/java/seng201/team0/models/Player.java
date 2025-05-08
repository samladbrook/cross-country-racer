package seng201.team0.models;

import java.util.List;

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
    public List<Car> getOwnedCarsList() {
        return ownedCarsList;
    }
    public Difficulty getDifficulty() {
        return difficulty;
    }
    public int getRacesRemaining() {
        return racesRemaining;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

}