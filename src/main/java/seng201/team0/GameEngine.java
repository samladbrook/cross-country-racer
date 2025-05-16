package seng201.team0;

import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;
import seng201.team0.services.CarService;
import seng201.team0.services.RaceService;
import seng201.team0.services.ShopService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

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
    private int seasonLength;
    private boolean gameOver = false;
    private final ScreenNavigator navigator;
    private  List<RacerStatus> racerList = new ArrayList<>();

    public GameEngine(ScreenNavigator navigator) {
        this.navigator = navigator;
        this.raceService = new RaceService();
        this.carService = new CarService();
        this.raceList = raceService.getRaces();
        this.racesRemaining = this.seasonLength;
        navigator.launchSetupScreen(this);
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
        getRaceService().initRaces();
        navigator.launchRaceSelectionScreen(this);
    }
    public void raceProgressScreenWanted() {
        navigator.launchRaceProgressScreen(this);
    }
    public void raceCompletionScreenWanted() {
        getRaceService().rotateRace(getCurrentRace());
        navigator.launchRaceCompletionScreen(this);
    }


    public Route getCurrentRoute() {
        return currentRoute;
    }

    public void setCurrentRoute(Route currentRoute) {
        this.currentRoute = currentRoute;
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

    public Race getCurrentRace() {
        return currentRace;
    }

    public void setCurrentRace(Race currentRace) {
        this.currentRace = currentRace;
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

    public void startNewGame(String name, int balance, ArrayList<Car> ownedCarsList, Difficulty difficulty){
        this.difficulty = difficulty;
        Player player = new Player(name, balance, ownedCarsList, difficulty, seasonLength);
        this.seasonLength = getSeasonLength();
        this.player = player;
        mainMenuScreenWanted();

    }

    public List<RacerStatus> getRacerList() {
        return racerList;
    }

    public void generateRacerList() {
        Random rand = new Random();

        int numOpponents = 50;//currentRace.getNumOpponents();
        Car playerCar = null;//player.getCurrentSelectedCar();
        List<Car> possibleOppCars = carService.getDefaultCarsList();

        if (difficulty == Difficulty.ROOKIE){
            possibleOppCars = possibleOppCars.subList(3, 6); //should be the three slowest cars
        }
        for (int i = 0; i < numOpponents; i++){
            Car racerCar = possibleOppCars.get(rand.nextInt(0, possibleOppCars.size()));
            RacerStatus curStatus = new RacerStatus(racerCar,
                    0.0, 0.0,
                    Double.parseDouble(racerCar.getSpeed()), false);
            racerList.add(curStatus);
//            System.out.println(racerCar.toString());
        }
    }



}


