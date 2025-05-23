package seng201.team0.models;

import java.util.List;

/**
 * Represents a race event including the key data of the race
 */
public class Race {
    private String name;
    private int durationHours;
    private int prizeMoney;
    private List<Route> routes;
    private int numOpponents;

    /**
     * Constructs a Race object with properties
     *
     * @param name the name of the race
     * @param durationHours the length of the race in hours
     * @param prizeMoney the amount of money awarded to the winner
     * @param routes a list of route options available for the race
     * @param numOpponents the number of opponents in the race
     */
    public Race(String name, int durationHours, int prizeMoney, List<Route> routes, int numOpponents) {
        this.name = name;
        this.durationHours = durationHours;
        this.prizeMoney = prizeMoney;
        this.routes = routes;
        this.numOpponents = numOpponents;
    }

    /**
     * get name
     * @return value
     */
    public String getName() {
        return name;
    }

    /**
     * get duration
     * @return value
     */
    public int getDurationHours() {
        return durationHours;
    }

    /**
     * get prize money
     * @return value
     */
    public int getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * get routes
     * @return value
     */
    public List<Route> getRoutes() {
        return routes;
    }

    /**
     * get default routes
     * @return value
     */
    public Route getDefualtRoute(){
        return routes.getFirst();
    }

    /**
     * get num opponents
     * @return value
     */
    public int getNumOpponents() {
        return numOpponents;
    }

}
