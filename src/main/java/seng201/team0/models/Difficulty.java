package seng201.team0.models;

/**
 * enum represents game difficulty settings
 */
public enum Difficulty {
    ROOKIE(1000, 1.0, 0.1),
    PRO(70, 0.75, 0.25);

    private final int startingBalance;
    private final double rewardMultiplier;
    private final double randomEventChance;

    /**
     * Constructs a Difficulty enum with specified gameplay parameters
     * @param startingBalance amount of money a player starts with
     * @param rewardMultiplier rewardMultiplier
     * @param randomEventChance randomEventChance
     */
    Difficulty(int startingBalance, double rewardMultiplier, double randomEventChance) {
        this.startingBalance = startingBalance;
        this.rewardMultiplier = rewardMultiplier;
        this.randomEventChance = randomEventChance;
    }

    public int getStartingBalance() {
        return this.startingBalance;
    }

}
