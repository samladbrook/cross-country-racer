package seng201.team0.unittests.services;

import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.services.CarService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the CarService class
 */
public class CarServiceTest {

    /**
     * Test that the default car list has expected number of cars in it
     */
    @Test
    public void testDefaultCarsListSize() {
        CarService carService = new CarService();
        List<Car> cars = carService.getDefaultCarsList();
        assertEquals(6, cars.size(), "There should be 6 default cars");
    }

    /**
     * Test that the first car of the default car list has the expected values
     */
    @Test
    public void testFirstCarHasExpectedValues() {
        CarService carService = new CarService();
        Car firstCar = carService.getDefaultCarsList().getFirst();

        assertEquals("Porsche 911 GT3RS", firstCar.getName());
        assertEquals("250", firstCar.getSpeed());
        assertEquals(30, firstCar.getRange());
        assertEquals(200, firstCar.getCost());
        assertEquals("Track-ready speed machine, aggressive styling", firstCar.getDescription());
    }

    /**
     * Test that the last car of the default car list has the expected values
     */
    @Test
    public void testLastCarHasExpectedValues() {
        CarService carService = new CarService();
        Car lastCar = carService.getDefaultCarsList().getLast();

        assertEquals("Lamborghini Aventador", lastCar.getName());
        assertEquals("100", lastCar.getSpeed());
        assertEquals(80, lastCar.getRange());
        assertEquals(40, lastCar.getCost());
        assertEquals("Loud, bold, raging V12 beast", lastCar.getDescription());
    }
}
