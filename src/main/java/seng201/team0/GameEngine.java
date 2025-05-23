package seng201.team0;

import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.*;
import seng201.team0.services.CarService;
import seng201.team0.services.PartShopService;
import seng201.team0.services.RaceService;
import seng201.team0.services.CarShopService;
//import seng201.team0.gui.SetupScreenController;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameEngine {
    private Player player;
    private List<Race> raceList;
    private Race currentRace;
    private Difficulty difficulty;
    private CarShopService carShopService;
    private PartShopService partShopService;
    private RaceService raceService;
    private CarService carService;
    private Route currentRoute;
    private int racesRemaining;
    private int seasonLength = 2;
    private boolean gameOver = false;
    private final ScreenNavigator navigator;
    private  List<RacerStatus> racerList = new ArrayList<>();
    private int lastRacePlacing;
    private double lastRaceDuration;
    private int lastRaceRandomEvents;
    private int lastRacePrizeMoney;
    private String lastRaceName;
    private List<RacerStatus> lastSortedRacers;
    private int startingBalance;
    private List<Integer> playersPlacings = new ArrayList<>();
    private int totalEarnings;

    public GameEngine(ScreenNavigator navigator) {
        this.navigator = navigator;
        this.raceService = new RaceService();
        this.carService = new CarService();
        this.carShopService = new CarShopService(this);
        this.partShopService = new PartShopService(this);
        this.raceList = raceService.getRaces();
        this.racesRemaining = this.seasonLength;
        navigator.launchSetupScreen(this);
    }

    public GameEngine() {
        this.navigator = null;
        this.raceService = new RaceService();
        this.carService = new CarService();
        this.carShopService = new CarShopService(this);
        this.partShopService = new PartShopService(this);
        this.raceList = raceService.getRaces();
        this.racesRemaining = this.seasonLength;
    }

    public int getLastRacePlacing(){ return lastRacePlacing;}
    public double getLastRaceDuration(){ return lastRaceDuration;}
    public int getLastRaceRandomEvents(){ return lastRaceRandomEvents;}
    public int getLastRacePrizeMoney(){ return lastRacePrizeMoney;}
    public String getLastRaceName() {return lastRaceName;}
    public void setLastRacePlacing(int lastRacePlacing) {
        this.lastRacePlacing = lastRacePlacing;
    }
    public void setLastRaceDuration(double lastRaceDuration) {
        this.lastRaceDuration = lastRaceDuration;
    }
    public void setLastRaceRandomEvents(int lastRaceRandomEvents) {
        this.lastRaceRandomEvents = lastRaceRandomEvents;
    }
    public void setLastRacePrizeMoney(int lastRacePrizeMoney) {
        this.lastRacePrizeMoney = lastRacePrizeMoney;
    }
    public void setLastRaceName(String lastRaceName) {
        this.lastRaceName = lastRaceName;
    }
    public void setLastSortedRacers(List<RacerStatus> sortedRacers) {
        this.lastSortedRacers = new ArrayList<>(sortedRacers);
    }
    public List<RacerStatus> getLastSortedRacers(){
        return lastSortedRacers;
    }
    public void setRacesRemaining(int racesRemaining) {
        this.racesRemaining = racesRemaining;
    }

    public void addToTotalEarnings(int totalEarnings) {
        this.totalEarnings += totalEarnings;
    }

    public void seasonFinished(){
        if (navigator != null) {
            navigator.LaunchFinishScreen(this);
        }
    }

    public int getTotalEarnings() {
        return totalEarnings;
    }

    public void addPlacing(int placing) {
        playersPlacings.add(placing);
    }

    public List<Integer> getPlayersPlacings() {
        return playersPlacings;
    }

    public void mainMenuScreenWanted() {
        if (navigator != null) {
            navigator.launchMainScreen(this);
        }
    }

    public void shopScreenWanted() {
        if (navigator != null) {
            navigator.launchShopScreen(this);
        }
    }
    public void garageScreenWanted() {
        if (navigator != null) {
            navigator.launchGarageScreen(this);
        }
    }
    public void raceSelectionScreenWanted() {
        getRaceService().initRaces();
        if (navigator != null) {
            navigator.launchRaceSelectionScreen(this);
        }
    }
    public void raceProgressScreenWanted() {
        if (navigator != null) {
            navigator.launchRaceProgressScreen(this);
        }
    }
    public void raceCompletionScreenWanted() {
        getRaceService().rotateRace(getCurrentRace());
        setRacesRemaining(racesRemaining - 1);
        if (navigator != null) {
            navigator.launchRaceCompletionScreen(this);
        }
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

    public int getRacesRemaining() {return racesRemaining;}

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
    public CarShopService getShopService() {return carShopService;}
    public PartShopService getPartShopService() {return partShopService;}

    public int getSeasonLength() {
        return seasonLength;
    }

    public void startNewGame(String name, int balance, ArrayList<Car> ownedCarsList, Difficulty difficulty){
        this.difficulty = difficulty;
        System.out.println(seasonLength + " " + racesRemaining);
        Player player = new Player(name, balance, ownedCarsList, difficulty, seasonLength);
        this.seasonLength = getSeasonLength();
        this.racesRemaining = seasonLength;
        this.player = player;
        mainMenuScreenWanted();

    }

    public List<RacerStatus> getRacerList() {
        return racerList;
    }

    public void raceFinished() {
        raceCompletionScreenWanted();
        resetRaceProgressState();
    }

    public void resetRaceProgressState(){
        currentRace = null;
        currentRoute = null;
        racerList.clear();
        lastRacePlacing = 0;
        lastRaceDuration = 0.0;
        lastRaceRandomEvents = 0;
        //lastRacePrizeMoney = 0;
        lastRaceName = null;
        lastSortedRacers = null;
    }

    public String getRacerName(){
        String[] FIRST_NAMES = {
                "Max", "Lewis", "Sebastian", "Nico", "Chase", "Hunter", "Jett", "Blaze", "Axel",
                "Ryder", "Enzo", "Cruz", "Rocco", "Logan", "Cole", "Dash", "Troy", "Mason", "Luca", "Phoenix"
        };
        String[] LAST_NAMES = {
                "Hamilton", "Verstappen", "Speed", "Andretti", "Montoya", "Storm", "Nitro", "Drift", "Blaze",
                "Throttle", "Powers", "Hunt", "Fury", "Diesel", "Rocket", "Maverick", "Vortex", "Torque", "Asphalt", "Burnett"
        };
        String first = FIRST_NAMES[(int) (Math.random() * FIRST_NAMES.length)];
        String last = LAST_NAMES[(int) (Math.random() * LAST_NAMES.length)];
        return first + " " + last;
    }

    public void generateRacerList() {
        Random rand = new Random();

        int numOpponents = currentRace.getNumOpponents();
        List<Car> possibleOppCars = carService.getDefaultCarsList();
        List<Integer> weightedList;

        if (difficulty == Difficulty.ROOKIE){
            weightedList = List.of(3,3,4,4,4,5,5,5,5);
            //possibleOppCars = possibleOppCars.subList(3, 6); //should be the three slowest cars
            //System.out.println(possibleOppCars);
        }
        else{
            weightedList = List.of(0,1,1,2,2,3,3,3,4,4,4,5,5,5,5);
        }
        for (int i = 0; i < numOpponents; i++){
            String name = getRacerName();
            Car racerCar = possibleOppCars.get(weightedList.get(rand.nextInt(0, weightedList.size())));
            RacerStatus curStatus = new RacerStatus(name, racerCar,
                    0.0, 0.0,
                    Double.parseDouble(racerCar.getSpeed()) * racerCar.getCurrentSpeed().getQualityMeasure(), false);
            racerList.add(curStatus);

        }
    }

    public void onQuitRequested() {
        System.exit(0);
    }



}


