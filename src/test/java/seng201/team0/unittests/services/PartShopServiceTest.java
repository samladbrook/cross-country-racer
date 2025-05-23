package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;
import seng201.team0.services.PartShopService;
import seng201.team0.GameEngine;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for PartShopServiceTest.
 */
public class PartShopServiceTest {

    private PartShopService partShopService;
    private GameEngine gameEngine;
    private Player player;
    private Car testCar;

    /**
     * Sets up the test environment before each type of test
     * Initializes game engine, testCar, player, and partShopService
     */
    @BeforeEach
    public void setup() {
        gameEngine = new GameEngine();

        testCar = new Car("TestCar", "100", 50, 100, "A test car");

        ArrayList<Car> ownedCars = new ArrayList<>();
        ownedCars.add(testCar);

        Difficulty difficulty = Difficulty.ROOKIE;
        player = new Player("Test name", 500, ownedCars, difficulty, 5);

        gameEngine.setPlayer(player);

        player.updateBalance(500);

        partShopService = new PartShopService(gameEngine);
    }

    /**
     * Tests that buying a part with enough money is successful
     * and that the players balance has been updated correctly
     */
    @Test
    void testBuyPartSuccessfully() {
        PartActionResult result = partShopService.buyPartChecks(testCar, PartType.ENGINE, PartQuality.GREAT);
        assertEquals(PartActionResult.SUCCESS_BUY, result);
        assertEquals(1000 - PartQuality.GREAT.getPrice(), player.getBalance());
        assertNotNull(testCar.checkPartOwnership(PartType.ENGINE, PartQuality.GREAT));
    }

    /**
     * Tests that buying a part with not enough money is unsuccessful,
     * and that the players balance does not update and the part is not considered owned
     */
    @Test
    void testBuyPartInsufficientFunds() {
//        Setting balance as 10
        player.updateBalance(-player.getBalance() + 10);

        PartActionResult result = partShopService.buyPartChecks(testCar, PartType.ENGINE, PartQuality.GREAT);
        assertEquals(PartActionResult.INSUFFICIENT_FUNDS, result);
        assertEquals(10, player.getBalance());
        assertNull(testCar.checkPartOwnership(PartType.ENGINE, PartQuality.GREAT));
    }

    /**
     * Tests that trying to buy a part that the player has already purchased,
     * is returned with the PartActionResult PART_OWNED
     */
    @Test
    void testBuyPartAlreadyOwned() {
        partShopService.buyPartChecks(testCar, PartType.ENGINE, PartQuality.GREAT);

        PartActionResult result = partShopService.buyPartChecks(testCar, PartType.ENGINE, PartQuality.GREAT);
        assertEquals(PartActionResult.PART_OWNED, result);
    }
}

