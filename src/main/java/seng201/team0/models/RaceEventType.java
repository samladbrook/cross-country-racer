package seng201.team0.models;

import java.util.Optional;
import java.util.Random;

/**
 * Enum representing the different types of random events that can occur
 * each event has a probability, a message and a effect and optionally a speed modifier and a time penalty
 */
public enum RaceEventType {
    /**
     * Set BREAKDOWN race event with probability, and effect
     */
    BREAKDOWN(0.05, "Your car broke down. Sorry thats a DNF", EventEffect.DNF),
    /**
     * Set STRANDED_TRAVELER race event with probability, effect, and value
     */
    STRANDED_TRAVELER(0.03, "You stopped to help a stranded traveler! (15 second penalty)", EventEffect.TIME_PENALTY, 15.0),
    /**
     * Set WEATHER race event with probability, effect, and value
     */
    WEATHER(0.08, "Heavy rain is slowing you down!", EventEffect.SPEED_MODIFIER, 0.8);

    private final double probability;
    private final String message;
    private final EventEffect effect;
    private final double timePenalty;
    private final double speedModifier;

    /**
     * Constructor for events that dont have a time penalty or speed modifier.
     *
     * @param probability the probability of the event occurring
     * @param message the message shown to the player
     * @param effect the type of effect this event has
     */
    RaceEventType(double probability, String message, EventEffect effect) {
        this(probability, message, effect, 0.0);
    }

    /**
     * Constructor for events with either a time penalty or speed modifier.
     *
     * @param probability the probability of the event occurring
     * @param message the message shown to the player
     * @param effect the type of effect this event has
     * @param value the time penalty in seconds or speed modifier, depending on effect type
     */
    RaceEventType(double probability, String message, EventEffect effect, double value){
        this.probability = probability;
        this.message = message;
        this.effect = effect;
        //assign the correct time penalty and speed modifier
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

    /**
     * Performs a probability-based roll to determine whether to occur
     *
     * @param rand the random number generator to use
     * @param reliability the car reliability
     * @return an Optional containing the triggered event type
     */
    public static Optional<RaceEventType> roll(Random rand, double reliability){
        double roll = rand.nextDouble();
        double totalProbability = 0.0;

        //loop through the event types
        for (RaceEventType type : values()) {
            double probability = type.probability;
            if (type == RaceEventType.BREAKDOWN) {
                probability *= (1-reliability);
            }
            //check if the event should be triggered
            totalProbability += probability;
            if (roll <= totalProbability) {
                return Optional.of(type);
            }
        }
        //return empty if nothing was triggered
        return Optional.empty();
    }

    /**
     * Getter for speed speedModifier
     * @return speedModifier
     */
    public double getSpeedModifier() {
        return speedModifier;
    }

    /**
     * Getter for probability
     * @return probability
     */
    public double getProbability() {
        return probability;
    }

    /**
     * Getter for message
     * @return message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Getter for effect
     * @return effect
     */
    public EventEffect getEffect(){
        return effect;
    }

    /**
     * Getter for timePenalty
     * @return timePenalty
     */
    public double getTimePenalty() {
        return timePenalty;
    }
}
