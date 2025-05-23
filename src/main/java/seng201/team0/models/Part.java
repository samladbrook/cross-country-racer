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

    public PartType getPartType() {
        return partType;
    }

    public PartQuality getPartQuality() {
        return partQuality;
    }

}
