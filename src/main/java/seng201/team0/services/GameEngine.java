package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.Difficulty;
import seng201.team0.models.Player;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    private Player player;
    private List<Race> raceList;
    private Race currentRace;
    private ShopService shopService;
    private RaceService raceService;
    private int racesRemaining;
    private int seasonLength = 5;
    private boolean gameOver = false;

    public GameEngine() {
        //Race races[] = (new Race("Piston Cup", 3, 80,
          //      new Route("The high-stakes tie-breaker race to crown the season’s champion.",
            //            20, 2, 7.0), ), )
        raceList = new ArrayList<Race>();
    }

    private void setSeasonLength(int seasonLength) {
        this.seasonLength = seasonLength;
    }

    private int getSeasonLength() {
        return seasonLength;
    }

    public void startNewGame(String name, int balance, List<Car> carsList, Difficulty difficulty, int seasonLength){
        Player player = new Player(name, balance, carsList, difficulty, seasonLength);
        setSeasonLength(seasonLength);
        this.player = player;

}



}


