package seng201.team0.models;

/**
 * Represents a car part with a specific type and quality.
 */
public class Part {

    private final PartType partType;
    private final PartQuality partQuality;

    /**
     * Constructs a new part with a given part type and quality
     * @param partType type of part
     * @param partQuality quality of part
     */
    public Part(PartType partType, PartQuality partQuality) {
        this.partType = partType;
        this.partQuality = partQuality;
    }

    /**
     * get part type
     * @return value
     */
    public PartType getPartType() {
        return partType;
    }

    /**
     * get quality
     * @return value
     */
    public PartQuality getPartQuality() {
        return partQuality;
    }

    /**
     * Method for unit test:
     * testPartsWithSameTypeAndQualityAreEqual()
     * @param obj object
     * @return boolean true if they are equal, false if not
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Part other = (Part) obj;
        return partType == other.partType && partQuality == other.partQuality;
    }

}
