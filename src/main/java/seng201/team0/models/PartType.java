package seng201.team0.models;

/**
 * Enum representing different types of car parts and the stat they affect
 */
public enum PartType {
    /**
     * Set TIRES part type with part name and stat effected
     */
    TIRES("Tires", "Speed"),
    /**
     * Set BRAKES part type with part name and stat effected
     */
    BRAKES("Brakes", "Handling"),
    /**
     * Set ENGINE part type with part name and stat effected
     */
    ENGINE("Engine", "Reliability");

    private String statEffected;
    private String partName;

    /**
     * Constructor to set part name and stat effected
     * @param partName
     * @param statEffected
     */
    PartType(String partName, String statEffected) {
        this.partName = partName;
        this.statEffected = statEffected;
    }

    /**
     * Part name getter
     * @return part name
     */
    public String getPartName() {
        return partName;
    }
}
