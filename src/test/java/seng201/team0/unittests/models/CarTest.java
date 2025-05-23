package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit test for the car class
 */
public class CarTest {
    private Car testCar;

    @BeforeEach
    public void setupTest() {
        testCar = new Car("TestCar", "100", 50, 100, "A test car");
    }

    /**
     * check the test adjusted speed works
     */
    @Test
    public void testAdjustedSpeedIncreasesWithTireQuality() {
        testCar.updateCurrentPart(PartType.TIRES, PartQuality.GREAT);
        double speedBest = testCar.getAdjustedSpeed();

        testCar.updateCurrentPart(PartType.TIRES, PartQuality.OK);
        double speedDefault = testCar.getAdjustedSpeed();

        assertTrue(speedBest > speedDefault, "Adjusted speed should be higher for better tyres");
    }

    /**
     * Test that buying a part add it to the right list
     */
    @Test
    public void testBuyPartAddsToOwnedParts() {
        Part newPart = new Part(PartType.ENGINE, PartQuality.GREAT);
        testCar.buyPart(newPart);
        assertTrue(testCar.getOwnedParts().contains(newPart), "list should include new part");
    }

    /**
     * Test the speed value that is a string is parsed correctly so can be used in calculations
     */
    @Test
    public void testGetAdjustedSpeedParsesSpeedCorrectly() {
        double expectedMinSpeed = 80.0;
        assertTrue(testCar.getAdjustedSpeed() >= expectedMinSpeed, "Adjusted speed should be base speed * 0.8");
    }
}
