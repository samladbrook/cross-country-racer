package seng201.team0;

import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;
import seng201.team0.services.CarService;
import seng201.team0.services.RaceService;
import seng201.team0.services.ShopService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameEngine {
    private Player player;
    private List<Race> raceList;
    private Race currentRace;
    private Difficulty difficulty;
    private ShopService shopService;
    private RaceService raceService;
    private CarService carService;
    private Route currentRoute;
    private int racesRemaining;
    private int seasonLength = 5;
    private boolean gameOver = false;
    private final ScreenNavigator navigator;

    public GameEngine(ScreenNavigator navigator) {
        this.navigator = navigator;
        this.raceService = new RaceService();
        this.carService = new CarService();
        this.raceList = raceService.getRaces();
        this.racesRemaining = raceList.size();
        navigator.launchSetupScreen(this);
    }

    public void onSetupComplete(){
        navigator.launchMainScreen(this);
    }
    public void mainMenuScreenWanted() {
        navigator.launchMainScreen(this);
    }

    public void shopScreenWanted() {
        navigator.launchShopScreen(this);
    }
    public void garageScreenWanted() {
        navigator.launchGarageScreen(this);
    }
    public void raceSelectionScreenWanted() {
        navigator.launchRaceSelectionScreen(this);
    }
//    public void raceProgressScreenWanted() {
//        navigator.
//    }
//    public


    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getRacesRemaining(){
        return racesRemaining;
    }



    public void setSeasonLength(int seasonLength) {
        this.seasonLength = seasonLength;
    }

    public RaceService getRaceService() {
        return raceService;
    }
    public CarService getCarService() {return carService;}

    public int getSeasonLength() {
        return seasonLength;
    }

    public void startNewGame(String name, int balance, Car[] ownedCarsList, Difficulty difficulty){
        this.difficulty = difficulty;
        Player player = new Player(name, balance, new ArrayList<>(Arrays.asList(ownedCarsList)), difficulty, seasonLength);
        this.seasonLength = getSeasonLength();
        this.player = player;
        onSetupComplete();

    }


    public void selectRaceAndRoute(Race race, Route route) {
        this.currentRace = race;
        this.currentRoute = route;
        // Optionally log or reset other state
    }
}


