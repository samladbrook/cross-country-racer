package seng201.team0.models;

/**
 * Represents possible outcomes of a car action result
 */
public enum CarActionResult {
    SUCCESS_BUY,
    SUCCESS_SELL,
    INSUFFICIENT_FUNDS,
    GARAGE_FULL,
    CAR_NOT_OWNED,
    UNKNOWN_ERROR;
}
