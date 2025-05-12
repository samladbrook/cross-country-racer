package seng201.team0.models;

import java.util.List;

public class Race {
    private String name;
    private int durationHours;
    private int prizeMoney;
    private List<Route> routes;
    private int numOpponents;

    public Race(String name, int durationHours, int prizeMoney, List<Route> routes, int numOpponents) {
        this.name = name;
        this.durationHours = durationHours;
        this.prizeMoney = prizeMoney;
        this.routes = routes;
        this.numOpponents = numOpponents;
    }


    public String getName() {
        return name;
    }
    public int getDurationHours() {
        return durationHours;
    }
    public int getPrizeMoney() {
        return prizeMoney;
    }
    public List<Route> getRoutes() {
        return routes;
    }
    public Route getDefualtRoute(){
        return routes.getFirst();
    }
    public int getNumOpponents() {
        return numOpponents;
    }

}
