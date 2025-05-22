package seng201.team0.models;

public enum Difficulty {
    ROOKIE(1000, 1.0, 0.1),
    PRO(70, 0.75, 0.25);

    private final int startingBalance;
    private final double rewardMultiplier;
    private final double randomEventChance;

    Difficulty(int startingBalance, double rewardMultiplier, double randomEventChance) {
        this.startingBalance = startingBalance;
        this.rewardMultiplier = rewardMultiplier;
        this.randomEventChance = randomEventChance;
    }

    public int getStartingBalance() {
        return this.startingBalance;
    }

    public double getRewardMultiplier() {
        return this.rewardMultiplier;
    }

    public double getRandomEventChance() {
        return this.randomEventChance;
    }

}
