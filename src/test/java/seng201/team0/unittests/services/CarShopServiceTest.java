package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.GameEngine;
import seng201.team0.models.*;
import seng201.team0.services.CarShopService;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CarShopServiceTest {

    private GameEngine gameEngine;
    private CarShopService carShopService;
    private Car testCar;

    /**
     * initialize the setup, with a player, gameengine without screen navigator, and the car shop service,
     * a default owned car.
     */
    @BeforeEach
    void setup() {
        ArrayList<Car> ownedCars = new ArrayList<>();
        testCar = new Car("", "1", 1, 1, "test");
        ownedCars.add(testCar);
        Player player = new Player("TestPlayer", 1000, ownedCars, Difficulty.ROOKIE, 5);
        gameEngine = new GameEngine();
        gameEngine.setPlayer(player);
        carShopService = new CarShopService(gameEngine);
    }

    /**
     * this test checks the function that checks whether a player owns a car
     */
    @Test
    void testCarOwnedCheck_True() {
        int index = gameEngine.getCarService().getDefaultCarsList().indexOf(
                gameEngine.getCarService().getDefaultCarsList().get(0)
        );
        gameEngine.getPlayer().getOwnedCarsList().add(gameEngine.getCarService().getDefaultCarsList().get(index));
        assertTrue(carShopService.carOwnedCheck(index));
    }

    /**
     * this test is used to ensure the function that allows
     * players to buy cars is working correctly using a test car
     */
    @Test
    void testTryBuyCar() {
        Car newCar = new Car("", "1", 1, 1, "");
        CarActionResult result = carShopService.tryBuyCar(newCar);
        assertEquals(CarActionResult.SUCCESS_BUY, result);
    }

    /**
     * this test is used to chcek that if the player doesnt have enough money
     * they car cannot be brought with a test car
     */
    @Test
    void testTryBuyCarButInsufficientFunds() {
        Car expensiveCar = new Car("", "1", 1, 10000, "");
        CarActionResult result = carShopService.tryBuyCar(expensiveCar);
        assertEquals(CarActionResult.INSUFFICIENT_FUNDS, result);
    }

    /**
     * this test is used to ensure the player cannnot buy a car if
     * they already own the maximun possible
     */
    @Test
    void testTryBuyCarButSlotsFull() {
        for (int i = 0; i < 4; i++) {
            gameEngine.getPlayer().addPurchasedCar(
                    new Car(String.valueOf(i), "1", 1, 1, "")
            );
        }
        Car anotherCar = new Car("A", "1", 1, 1, "hopefully garage full");
        CarActionResult result = carShopService.tryBuyCar(anotherCar);
        assertEquals(CarActionResult.GARAGE_FULL, result);
    }

    /**
     * this test ensures that the player can sell a car successfully
     */
    @Test
    void testTrySellCarIsSuccess() {
        Car sellCar = new Car("", "1", 1, 1, "sell");
        gameEngine.getPlayer().addPurchasedCar(sellCar);
        CarActionResult result = carShopService.trySellCar(sellCar);
        assertEquals(CarActionResult.SUCCESS_SELL, result);
    }

    /**
     * this test makes sure the player cannot sell their last car in their garage
     */
    @Test
    void testTrySellCarButCannotSellLastCar() {
        CarActionResult result = carShopService.trySellCar(testCar);
        assertEquals(CarActionResult.CAR_NOT_OWNED, result);
    }
}
