package seng201.team0.models;

/**
 * Enum representing different types of car parts and the stat they affect
 */
public enum PartType {
    TIRES("Tires", "Speed"),
    BRAKES("Brakes", "Handling"),
    ENGINE("Engine", "Reliability");

    private String statEffected;
    private String partName;

    PartType(String partName, String statEffected) {
        this.partName = partName;
        this.statEffected = statEffected;
    }

    public String getPartName() {
        return partName;
    }
}
