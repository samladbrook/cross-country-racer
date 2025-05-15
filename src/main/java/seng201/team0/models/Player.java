package seng201.team0.models;

import java.util.ArrayList;
import java.util.List;

import seng201.team0.gui.ScreenController;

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

    public Player(String name, int balance, ArrayList<Car> ownedCarsList, Difficulty difficulty, int racesRemaining) {
        this.name = name;
        this.balance = balance;
        this.ownedCarsList = ownedCarsList;
        this.difficulty = difficulty;
        this.racesRemaining = racesRemaining;
        this.currentSelectedCar = ownedCarsList.getFirst();
//        this.brakeQuality = currentSelectedCar.getPart(PartType.BRAKES).getCurrentQuality();
//        this.tyreQuality = currentSelectedCar.getPart(PartType.TIRES).getCurrentQuality();
//        this.engineQuality = currentSelectedCar.getPart(PartType.ENGINE).getCurrentQuality();
        this.playerScore = getPlayerScore();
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

    public void setCurrentSelectedCar(Car currentSelectedCar) {
        this.currentSelectedCar = currentSelectedCar;
    }

    public Car getCurrentSelectedCar() {
        if (ownedCarsList.contains(currentSelectedCar)) {
            return currentSelectedCar;
        }
        return ownedCarsList.getFirst();
    }

//    public Car getDefaultSelectedCar() {
//        for (Car car : ownedCarsList) {
//            if (car != null) {
//                return car;
//            }
//        }
////        This case will never reach
//        return ownedCarsList.getFirst();
//    }
    public double getPlayerScore(){
        //currently the part quality of the tyres is not changing the speed
        //speed is divided by 10 to decrease its impact
        //e.g. if speed = 11, reliability = 4, handling = 6
        //score = 8.3
        playerScore = ((Double.parseDouble(currentSelectedCar.getSpeed())/ 10) * 0.5 +
                (double) currentSelectedCar.getHandling().getValue() * 0.4 +
                (double) currentSelectedCar.getReliability().getValue() * 0.1);
        return playerScore;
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