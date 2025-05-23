package seng201.team0.unittests.services;

import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.GameEngine;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;
import seng201.team0.services.CarShopService;

import java.awt.desktop.ScreenSleepEvent;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class CarShopServiceTest {

    private CarShopService carShopService = new CarShopService(new GameEngine(new ScreenNavigator(new Stage())));
    private Car testCar;

    @BeforeEach
    void setup() {
        ArrayList<Car> ownedCars = new ArrayList<>();
        testCar = new Car("Test Car", "100", 50, 100, "Test Description");
        ownedCars.add(testCar);
        Player player = new Player("TestPlayer", 1000, ownedCars, Difficulty.PRO, 5);

    }

    @Test
    void testTryBuyCar_Success() {
        Car newCar = new Car("Buyable Car", "90", 40, 100, "Affordable car");
        CarActionResult result = carShopService.tryBuyCar(newCar);
        assertEquals(CarActionResult.SUCCESS_BUY, result);
    }

    @Test
    void testTryBuyCar_InsufficientFunds() {
        Car expensiveCar = new Car("Expensive Car", "200", 80, 10000, "Too expensive");
        CarActionResult result = carShopService.tryBuyCar(expensiveCar);
        assertEquals(CarActionResult.INSUFFICIENT_FUNDS, result);
    }


    @Test
    void testTrySellCar_CannotSellLastCar() {
        CarActionResult result = carShopService.trySellCar(testCar);
        assertEquals(CarActionResult.CAR_NOT_OWNED, result);
    }
}
