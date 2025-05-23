package seng201.team0.models;

public enum PartQuality {
    OK(0, "Ok", 0, 2, "0%"),
    GOOD(1, "Good", 25, 4, "20%"),
    GREAT(2, "Great", 40, 6, "40%");

    private final int index;
    private int price;
    private int qualityMeasure;
    private String name;
    private String performanceBoost;

    PartQuality(int index, String name, int price, int qualityMeasure, String performanceBoost) {
        this.index = index;
        this.price = price;
        this.qualityMeasure = qualityMeasure;
        this.name = name;
        this.performanceBoost = performanceBoost;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public int getPrice () {
        return this.price;
    }

    public int getQualityMeasure() {
        return this.qualityMeasure;
    }

    public String getPerformanceBoost() {
        return this.performanceBoost;
    }

}
