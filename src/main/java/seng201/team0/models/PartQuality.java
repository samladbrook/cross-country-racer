package seng201.team0.models;

public enum PartQuality {
    OK(0, 0, 2),
    GOOD(1, 15, 4),
    GREAT(2, 25, 6);

    private final int value;
    private int cost;
    private int qualityMeasure;

    PartQuality(int value, int cost, int qualityMeasure) {
        this.value = value;
        this.cost = cost;
        this.qualityMeasure = qualityMeasure;
    }

    public int getValue() {
        return this.value;
    }

    public int getCost () {
        return this.cost;
    }

    public int getQualityMeasure() {
        return this.qualityMeasure;
    }

}
