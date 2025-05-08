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
    private Difficulty difficulty;
    private ShopService shopService;
    private RaceService raceService;
    private int racesRemaining;
    private int seasonLength = 5;
    private boolean gameOver = false;

    public GameEngine() {
        this.raceService = new RaceService();
        this.raceList = raceService.getRaces();
        this.racesRemaining = raceList.size();

    }



    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getRacesRemaining(){
        return racesRemaining;
    }

    public Difficulty getDifficulty() {
        return player.getDifficulty();
    }
    public void setDifficulty(Difficulty difficulty) {
        //this.difficulty = player.setDifficulty(difficulty);
    }

    public void setSeasonLength(int seasonLength) {
        this.seasonLength = seasonLength;
    }

    public RaceService getRaceService() {
        return raceService;
    }

    public int getSeasonLength() {
        return seasonLength;
    }

    public void startNewGame(String name, int balance, List<Car> carsList, Difficulty difficulty, int seasonLength){
        Player player = new Player(name, balance, carsList, difficulty, seasonLength);
        setSeasonLength(seasonLength);
        this.player = player;

}



}


