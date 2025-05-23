package seng201.team0.models;

/**
 * Enum representing the quality of a part and how it affects performance and pricing
 */
public enum PartQuality {
    /**
     * Set OK part quality with index, name, price, quality measure, and performance boost
     */
    OK(0, "Ok", 0, 2, "0%"),
    /**
     * Set GOOD part quality with index, name, price, quality measure, and performance boost
     */
    GOOD(1, "Good", 25, 4, "20%"),
    /**
     * Set GREAT part quality with index, name, price, quality measure, and performance boost
     */
    GREAT(2, "Great", 40, 6, "40%");

    private final int index;
    private final int price;
    private final int qualityMeasure;
    private final String name;
    private final String performanceBoost;

    PartQuality(int index, String name, int price, int qualityMeasure, String performanceBoost) {
        this.index = index;
        this.price = price;
        this.qualityMeasure = qualityMeasure;
        this.name = name;
        this.performanceBoost = performanceBoost;
    }

    /**
     * get name
     * @return value
     */
    public String getName() {
        return this.name;
    }

    /**
     * get price
     * @return value
     */
    public int getPrice () {
        return this.price;
    }

    /**
     * get quality
     * @return value
     */
    public int getQualityMeasure() {
        return this.qualityMeasure;
    }

    /**
     * get performance boost
     * @return value
     */
    public String getPerformanceBoost() {
        return this.performanceBoost;
    }

}
