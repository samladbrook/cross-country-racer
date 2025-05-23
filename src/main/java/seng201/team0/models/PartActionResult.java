package seng201.team0.models;

/**
 * Represents possible outcomes of a part action result
 */
public enum PartActionResult {
    /**
     * On a successful part buy
     */
    SUCCESS_BUY,
    /**
     * On a successful part sell
     */
    SUCCESS_SELL,
    /**
     * On insufficient funds to buy part
     */
    INSUFFICIENT_FUNDS,
    /**
     * On part already owned when trying to buy
     */
    PART_OWNED,
    /**
     * On part not owned when trying to sell
     */
    PART_NOT_OWNED;
}
