package seng201.team0.models;

/**
 * enum represents game difficulty settings
 */
public enum Difficulty {
    /**
     * Set rookie type balance, reward multiplier, random event chance
     */
    ROOKIE(100, 1.0, 0.1),
    /**
     * Set pro type balance, reward multiplier, random event chance
     */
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

    /**
     * Get starting balance
     * @return starting balance value
     */
    public int getStartingBalance() {
        return this.startingBalance;
    }

}