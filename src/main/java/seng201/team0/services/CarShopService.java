package seng201.team0.services;

import seng201.team0.GameEngine;
import seng201.team0.models.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Handles the logic related to buying and selling cars in the game.
 */
public class CarShopService {

    private final GameEngine gameEngine;

    /**
     * Constructs a new CarShopService instance with a reference to the game engine.
     * @param gameEngine Game engine
     */
    public CarShopService(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    /**
     * Method checks if Car is owned
     * @param carIndex car index of the car in subject
     * @return boolean, true if car is owned by player, false if not
     */
    public boolean carOwnedCheck(int carIndex) {
        return gameEngine.getPlayer().getOwnedCarsList().contains(gameEngine.getCarService().getDefaultCarsList().get(carIndex));
    }

    /**
     * Method attempts to buy car
     * Returns result of attempt (Error message or success message)
     * @param car trying to buy
     * @return CarActionResult which is used to output a helpful message to the player
     */
    public CarActionResult tryBuyCar(Car car) {
        if (!gameEngine.getPlayer().canAfford(car.getCost())) {
            return CarActionResult.INSUFFICIENT_FUNDS;
        } else if (gameEngine.getPlayer().getNumOwnedCars() >= 5) {
            return CarActionResult.GARAGE_FULL;
        } else {
            gameEngine.getPlayer().addPurchasedCar(car);
            return CarActionResult.SUCCESS_BUY;
        }
    }

    /**
     * Method attempts to sell car
     * Returns result of attempt (Error message or success message)
     * @param car trying to sell
     * @return CarActionResult which is used to output a helpful message to the player
     */
    public CarActionResult trySellCar(Car car) {
        if (gameEngine.getPlayer().getNumOwnedCars() > 1) {

            gameEngine.getPlayer().removeSoldCar(car);
            removeOwnedParts(car);

            return CarActionResult.SUCCESS_SELL;
        } else {
            return CarActionResult.CAR_NOT_OWNED;
        }
    }

    /**
     * Method removes all non-OK parts as car has been sold
     * @param car sold car
     */
    public void removeOwnedParts(Car car) {
        List<Part> carParts = car.getOwnedParts();
        List<Part> partsToRemove = new ArrayList<>();

        for (Part part : carParts) {
            if (part.getPartQuality() != PartQuality.OK) {
                gameEngine.getPlayer().updateBalance(part.getPartQuality().getPrice());
                partsToRemove.add(part);
            }
        }
        carParts.removeAll(partsToRemove);
    }
}
