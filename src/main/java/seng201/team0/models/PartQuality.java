package seng201.team0.models;

public enum PartQuality {
    OK(0, "Ok", 10, 2),
    GOOD(1, "Good", 25, 4),
    GREAT(2, "Great", 40, 6);

    private final int index;
    private int price;
    private int qualityMeasure;
    private String name;

    PartQuality(int index, String name, int price, int qualityMeasure) {
        this.index = index;
        this.price = price;
        this.qualityMeasure = qualityMeasure;
        this.name = name;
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

}
