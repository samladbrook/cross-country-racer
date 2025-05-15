package seng201.team0.models;

public enum PartQuality {
    OK(0, "Ok", 10, 2),
    GOOD(1, "Good", 25, 4),
    GREAT(2, "Great", 40, 6);

    private final int value;
    private int price;
    private int qualityMeasure;
    private String name;

    PartQuality(int value, String name, int price, int qualityMeasure) {
        this.value = value;
        this.price = price;
        this.qualityMeasure = qualityMeasure;
        this.name = name;
    }

    public int getValue() {
        return this.value;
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

}
