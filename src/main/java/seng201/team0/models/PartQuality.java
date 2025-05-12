package seng201.team0.models;

public enum PartQuality {
    OK(1),
    GOOD(2),
    GREAT(3);

    private final int value;

    PartQuality(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

}
