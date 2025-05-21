package seng201.team0.models;

import java.util.Optional;
import java.util.Random;

public enum RaceEventType {
    BREAKDOWN(0.05, "Your car broke down. Sorry thats a DNF", EventEffect.DNF),
    STRANDED_TRAVELER(0.03, "You stopped to help a stranded traveler! (15 second penalty)", EventEffect.TIME_PENALTY, 15.0),
    WEATHER(0.08, "Heavy rain is slowing you down!", EventEffect.SPEED_MODIFIER, 0.8);

    private final double probability;
    private final String message;
    private final EventEffect effect;
    private final double timePenalty;
    private final double speedModifier;

    RaceEventType(double probability, String message, EventEffect effect) {
        this(probability, message, effect, 0.0);
    }

    RaceEventType(double probability, String message, EventEffect effect, double value){
        this.probability = probability;
        this.message = message;
        this.effect = effect;
        if (effect == EventEffect.TIME_PENALTY) {
            this.timePenalty = value;
        }
        else{
            this.timePenalty = 0.0;
        }
        if (effect == EventEffect.SPEED_MODIFIER) {
            this.speedModifier = value;
        }
        else{
            this.speedModifier = 1.0;
        }
    }

    public static Optional<RaceEventType> roll(Random rand, double reliability){
        double roll = rand.nextDouble();
        double totalProbability = 0.0;

        for (RaceEventType type : values()) {
            double probability = type.probability;
            if (type == RaceEventType.BREAKDOWN) {
                probability *= (1-reliability);
            }

            totalProbability += probability;
            if (roll <= totalProbability) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }

    public double getSpeedModifier() {
        return speedModifier;
    }

    public double getProbability() {
        return probability;
    }

    public String getMessage() {
        return message;
    }

    public EventEffect getEffect(){
        return effect;
    }

    public double getTimePenalty() {
        return timePenalty;
    }
}
