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

    public Route(String routeName, String description, int distanceKm, int fuelStops, double difficultyRating) {
        this.routeName = routeName;
        this.description = description;
        this.distanceKm = distanceKm;
        this.fuelStops = fuelStops;
        this.difficultyRating = difficultyRating;
    }
    public String getDescription() {
        return description;
    }
    public int getDistanceKm() {
        return distanceKm;
    }
    public int getFuelStops() {
        return fuelStops;
    }
    public double getDifficultyRating() {
        return difficultyRating;
    }

    @Override
    public String toString() {
        return routeName;
    }
}
