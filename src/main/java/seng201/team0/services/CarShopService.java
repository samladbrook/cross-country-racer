package seng201.team0.services;

import seng201.team0.GameEngine;
import seng201.team0.models.*;

import java.util.ArrayList;
import java.util.List;

public class CarShopService {

    private final GameEngine gameEngine;

    public CarShopService(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public boolean carOwnedCheck(int carIndex) {
        return gameEngine.getPlayer().getOwnedCarsList().contains(gameEngine.getCarService().getDefaultCarsList().get(carIndex));
    }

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

    public CarActionResult trySellCar(Car car) {
        if (gameEngine.getPlayer().getNumOwnedCars() > 1) {

            gameEngine.getPlayer().removeSoldCar(car);
            removeOwnedParts(car);

            return CarActionResult.SUCCESS_SELL;
        } else {
            return CarActionResult.CAR_NOT_OWNED;
        }
    }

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
