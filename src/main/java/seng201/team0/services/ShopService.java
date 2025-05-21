package seng201.team0.services;

import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;
import seng201.team0.models.*;

import java.util.List;
import java.util.Map;

public class ShopService {

    private final GameEngine gameEngine;

    public ShopService(GameEngine gameEngine) {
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
            return CarActionResult.SUCCESS_SELL;
        } else {
            return CarActionResult.CAR_NOT_OWNED;
        }

    }
}
