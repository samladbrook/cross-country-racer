package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;
import seng201.team0.services.RaceSimulationService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RaceSimulationServiceTest {
    private RaceSimulationService simulationService;


    @BeforeEach
    void setUp() {
        simulationService = new RaceSimulationService();
    }

    /**
     * this tests checks the calculate prize money function to ensure it is getting the correct value
     */
    @Test
    void testCalculatePrizeMoney() {
        Race race = new Race("Test", 2, 100, List.of(), 5);
        assertEquals(100, simulationService.calculatePrizeMoney(1, race));
        assertEquals(80, simulationService.calculatePrizeMoney(2, race));
        assertEquals(10, simulationService.calculatePrizeMoney(15, race));
    }

    /**
     * this test ensure the fuel stop function is working and calculating the correct fuel fractions for the number
     * of fuel stops
     */
    @Test
    void testGetFuelStopFractions() {
        Route route = new Route("Test", "", 100, 4, 6.0);
        List<Double> fractions = simulationService.getFuelStopFractions(route);
        assertEquals(List.of(0.2, 0.4, 0.6, 0.8), fractions);
    }

    /**
     * this tests ensures the racers are progressed throughout the route
     */
    @Test
    void testUpdateRacersProgress() {
        Car car = new Car("Testcar", "150", 100, 100, "");
        RacerStatus racer = new RacerStatus("player", car, 0, 0, 150, true);
        Route route = new Route("test Route", "", 100, 2, 5.0);
        List<RacerStatus> racers = new ArrayList<>();
        racers.add(racer);

        double before = racer.getProgress();
        simulationService.updateRacersProgress(racers, route);
        double after = racer.getProgress();

        assertTrue(after > before, "Racer should have moved on track");
    }

    /**
     * this test checks that the placing is correct
     */
    @Test
    void testGetPlacing() {
        Car car = new Car("", "100", 100, 100, "");
        RacerStatus player = new RacerStatus("", car, 5, 0.9, 100, true);
        RacerStatus opponent = new RacerStatus("", car, 10, 0.8, 100, false);

        List<RacerStatus> racers = new ArrayList<>();
        racers.add(opponent);
        racers.add(player);

        int placing = simulationService.getPlacing(racers, player);
        assertEquals(1,placing);
    }
}
