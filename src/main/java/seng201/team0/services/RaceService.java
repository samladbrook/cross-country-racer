package seng201.team0.services;

import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.*;

/**
 * Service class responsible for managing the list of races,
 * including shuffling visible races during
 */
public class RaceService {
    private final List<Race> raceList = new ArrayList<>();
    private List<Race> visibleRaces = new ArrayList<>();
    private Race hiddenRace;

    /**
     * Constructs the RaceService and initializes all races and routes
     */
    public RaceService() {
        //declare and add all routes
        List<Route> race1Routes = List.of(
                new Route("Super Oval","NASCAR-style super oval – pure speed.", 30, 1, 5.0),
                new Route("Speedway","Speedway with infield shortcut – risky but rewarding.", 20, 1, 7.5)
        );
        List<Route> race2Routes = List.of(
                new Route("Constal Cliffs","Coastal cliffs – tight curves above the sea.", 90, 3, 6.0),
                new Route("City Streets","Neon city streets – bright lights and sharp turns.", 70, 2, 8.0)
        );
        List<Route> race3Routes = List.of(
                new Route("Sand Straightaway","Wet sand straightaway – drag race style.", 50, 1, 3.0),
                new Route("Woodland Trail","Woodland trail – forest mud and fallen logs.", 20, 1, 7.0)
        );
        List<Route> race4Routes = List.of(
                new Route("Mountain Pass", "Alpine switchbacks – icy patches and altitude.", 60, 2, 6.5),
                new Route("Glacier Tunnel", "A long frozen tunnel with unpredictable grip.", 40, 2, 7.8)
        );
        //declare and add all races to the racelist
        raceList.addAll(List.of(
                new Race("Piston Cup", 2, 80, race1Routes, 20),
                new Race("World Grand Prix", 4, 70, race2Routes, 100),
                new Race("New Zealand 500", 6, 100, race3Routes, 50),
                new Race("Arctic Apex", 5, 90, race4Routes, 75)
        ));    }

    /**
     * get races
     * @return vslue
     */
    public List<Race> getRaces() {
        return raceList;
    }

    /**
     * used to shuffle the shown races
     */
    public void initRaces() {
        Collections.shuffle(raceList);
        visibleRaces = new ArrayList<>(raceList.subList(0, 3));
        hiddenRace = raceList.get(3);
    }

    /**
     * get races
     * @return value
     */
    public List<Race> getVisibleRaces() {
        return visibleRaces;
    }

    /**
     * rotate the races shown
     * @param completedRace the race that was just done
     */
    public void rotateRace(Race completedRace) {
        visibleRaces.remove(completedRace);
        visibleRaces.add(hiddenRace);
        hiddenRace = completedRace;
    }

}
