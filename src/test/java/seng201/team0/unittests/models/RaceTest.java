package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for the race class
 */
public class RaceTest {

    private Race race;
    private Route route1;
    private Route route2;


    @BeforeEach
    public void setupTest() {
        route1 = new Route("A", "easy", 50, 2, 6.0);
        route2 = new Route("B", "hard", 30, 3, 7.5);
        race = new Race("Test Race", 2, 100, List.of(route1, route2), 8);
    }

    /**
     * test the race name is correct
     */
    @Test
    public void testRaceNameIsCorrect() {
        assertEquals("Test Race", race.getName());
    }

    /**
     * test the prize money is crrect
     */
    @Test
    public void testPrizeMoneyIsCorrect() {
        assertEquals(100, race.getPrizeMoney());
    }

    /**
     * test the defulat race is the first one in the list
     */
    @Test
    public void testDefaultRouteIsFirstInList() {
        assertEquals(route1, race.getDefualtRoute());
    }
}
