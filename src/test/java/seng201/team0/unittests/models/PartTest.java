package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Part;
import seng201.team0.models.PartQuality;
import seng201.team0.models.PartType;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit test for the Part class
 */
public class PartTest {

    private Part testPart;

    @BeforeEach
    public void setupTest() {
        testPart = new Part(PartType.ENGINE, PartQuality.GREAT);
    }

    /**
     * Test part type is correctly set
     */
    @Test
    public void testPartTypeIsSetCorrectly() {
        assertEquals(PartType.ENGINE, testPart.getPartType(), "Part type should be ENGINE");
    }

    /**
     * Test part quality is correctly set
     */
    @Test
    public void testPartQualityIsSetCorrectly() {
        assertEquals(PartQuality.GREAT, testPart.getPartQuality(), "Part quality should be GREAT");
    }

    @Test
    public void testPartsWithSameTypeAndQualityAreEqual() {
        Part part1 = new Part(PartType.BRAKES, PartQuality.GREAT);
        Part part2 = new Part(PartType.BRAKES, PartQuality.GREAT);

        assertEquals(part1, part2, "Parts with same type and quality should be equal");
    }
}
