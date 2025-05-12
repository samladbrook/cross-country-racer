package seng201.team0.models;

public class Part {

    private Car car;
    private PartQuality partQuality;

    public Part(Car car, Difficulty difficulty, PartQuality partQuality) {
        this.car = car;
        this.partQuality = partQuality;
    }

    public PartQuality getPartQuality() {
        return partQuality;
    }

    public void setPartQuality(PartQuality partQuality) {
        this.partQuality = partQuality;
    }
}
