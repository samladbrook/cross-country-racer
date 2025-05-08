package seng201.team0.services;

import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.ArrayList;
import java.util.List;

public class RaceService {
    //private List<Race> raceList;
    private final List<Race> raceList = new ArrayList<>();

    public RaceService() {
        getRaces();
    }

    public List<Race> getRaces() {
        List<Route> race1Routes = List.of(
                new Route("Super Oval","NASCAR-style super oval – pure speed.", 30, 2, 5.0),
                new Route("Speedway","Speedway with infield shortcut – risky but rewarding.", 20, 1, 7.5)
        );
        List<Route> race2Routes = List.of(
                new Route("Constal Cliffs","Coastal cliffs – tight curves above the sea.", 100, 4, 6.0),
                new Route("City Streets","Neon city streets – bright lights and sharp turns.", 70, 3, 8.0)
        );
        List<Route> race3Routes = List.of(
                new Route("Sand Straightaway","Wet sand straightaway – drag race style.", 50, 1, 3.0),
                new Route("Woodland Trail","Woodland trail – forest mud and fallen logs.", 20, 2, 7.0)
        );
        raceList.addAll(List.of(new Race("Piston Cup", 2, 80, race1Routes, 20), new Race("World Grand Prix", 4, 70, race2Routes, 100), new Race("New Zealand 500", 6, 100, race3Routes, 50)));
        return raceList;
    }
}
