package seng201.team0.models;

public enum RandomEventType {
    BREAKDOWN(2),
    WEATHER(3),
    TRAVELER(1),
    BONUS(1),
    LEAK(2);

    private final int weighting;

    RandomEventType(int weighting) {
        this.weighting = weighting;
    }

    public int getWeighting() {
         return weighting;
    }

    public int getTotalWeighting() {
        int total = 0;
        for (RandomEventType randomEventType : RandomEventType.values()) {
            total += randomEventType.getWeighting();
        }
        return total;
    }

}
