package seng201.team0.models;

/**
 * Represents possible outcomes of a car action result
 */
public enum CarActionResult {
    /**
     * On a successful car buy
     */
    SUCCESS_BUY,
    /**
     * On a successful car sell
     */
    SUCCESS_SELL,
    /**
     * On insufficient funds to buy car
     */
    INSUFFICIENT_FUNDS,
    /**
     * When maximum of 5 cars is in garage and buy attempt is made
     */
    GARAGE_FULL,
    /**
     * On trying to sell a un-owned car
     */
    CAR_NOT_OWNED,
    /**
     * On random error, not ones stated above
     */
    UNKNOWN_ERROR;
}
