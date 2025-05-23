package seng201.team0.models;

/**
 * Represents a race route with relevant characteristics
 */
public class Route {
    private final String routeName;
    private final String description;
    private final int distanceKm;
    private final int fuelStops;
    private final double difficultyRating;

    /**
     * Constructor for route setting
     * @param routeName set as routeName
     * @param description set as description
     * @param distanceKm set as distanceKm
     * @param fuelStops set as fuelStops
     * @param difficultyRating set as difficultyRating
     */
    public Route(String routeName, String description, int distanceKm, int fuelStops, double difficultyRating) {
        this.routeName = routeName;
        this.description = description;
        this.distanceKm = distanceKm;
        this.fuelStops = fuelStops;
        this.difficultyRating = difficultyRating;
    }

    /**
     * Getter for description
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Getter for distanceKm
     * @return distanceKm
     */
    public int getDistanceKm() {
        return distanceKm;
    }

    /**
     * Getter for fuelStops
     * @return fuelStops
     */
    public int getFuelStops() {
        return fuelStops;
    }

    /**
     * Getter for difficultyRating
     * @return difficultyRating
     */
    public double getDifficultyRating() {
        return difficultyRating;
    }

    /**
     * Override toString method
     * @return routeName
     */
    @Override
    public String toString() {
        return routeName;
    }
}
