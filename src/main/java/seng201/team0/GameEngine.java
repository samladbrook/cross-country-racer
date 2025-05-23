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

/**
 * main class responsible for handling all the game state and transisitions between screens
 */
public class GameEngine {
    //default local variables used throughout the game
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
    private int seasonLength;
    private final ScreenNavigator navigator;
    private  List<RacerStatus> racerList = new ArrayList<>();
    private int lastRacePlacing;
    private double lastRaceDuration;
    private int lastRaceRandomEvents;
    private int lastRacePrizeMoney;
    private String lastRaceName;
    private List<RacerStatus> lastSortedRacers;
    private List<Integer> playersPlacings = new ArrayList<>();
    private int totalEarnings;

    /**
     * Constructor used when the game is being run with GUI, initializes everything and launches the set up screen
     * @param navigator value
     */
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

    /**
     * this is an alternative contructor used for testing, e.i. when the gui is not being ran,
     * and therefore a screen navigator object isnt required
     */
    public GameEngine() {
        this.navigator = null;
        this.raceService = new RaceService();
        this.carService = new CarService();
        this.carShopService = new CarShopService(this);
        this.partShopService = new PartShopService(this);
        this.raceList = raceService.getRaces();
        this.racesRemaining = this.seasonLength;
    }

    //getters and setters for the last race result

    /**
     * get last race placing
     * @return placing
     */
    public int getLastRacePlacing(){ return lastRacePlacing;}

    /**
     * get last race duration
     * @return duration
     */
    public double getLastRaceDuration(){ return lastRaceDuration;}

    /**
     * get last random events count
     * @return value
     */
    public int getLastRaceRandomEvents(){ return lastRaceRandomEvents;}

    /**
     * get last prize money value
     * @return value
     */
    public int getLastRacePrizeMoney(){ return lastRacePrizeMoney;}

    /**
     * set last race placing
     * @param lastRacePlacing value
     */
    public void setLastRacePlacing(int lastRacePlacing) {
        this.lastRacePlacing = lastRacePlacing;
    }

    /**
     * set last race duration
     * @param lastRaceDuration duration
     */
    public void setLastRaceDuration(double lastRaceDuration) {
        this.lastRaceDuration = lastRaceDuration;
    }

    /**
     * set last race num of random events
     * @param lastRaceRandomEvents value
     */
    public void setLastRaceRandomEvents(int lastRaceRandomEvents) {
        this.lastRaceRandomEvents = lastRaceRandomEvents;
    }

    /**
     * last race prize money
     * @param lastRacePrizeMoney value
     */
    public void setLastRacePrizeMoney(int lastRacePrizeMoney) {
        this.lastRacePrizeMoney = lastRacePrizeMoney;
    }

    /**
     * set lsat race name
     * @param lastRaceName value
     */
    public void setLastRaceName(String lastRaceName) {
        this.lastRaceName = lastRaceName;
    }

    /**
     * set last race list
     * @param sortedRacers value
     */
    public void setLastSortedRacers(List<RacerStatus> sortedRacers) {
        this.lastSortedRacers = new ArrayList<>(sortedRacers);
    }

    /**
     * get last race list
     * @return value
     */
    public List<RacerStatus> getLastSortedRacers(){
        return lastSortedRacers;
    }

    /**
     * set last race remainging
     * @param racesRemaining value
     */
    public void setRacesRemaining(int racesRemaining) {
        this.racesRemaining = racesRemaining;
    }

    /**
     * this method is used to add earning to the total earning value
     * @param totalEarnings earning just earnt, to be added
     */
    public void addToTotalEarnings(int totalEarnings) {
        this.totalEarnings += totalEarnings;
    }

    /**
     * this method is used to launch the finish screen
     */
    public void seasonFinished(){
        if (navigator != null) {
            navigator.LaunchFinishScreen(this);
        }
    }

    /**
     * get total earnings
     * @return value
     */
    public int getTotalEarnings() {
        return totalEarnings;
    }

    /**
     * this method is used to add a placing value to the list for the finish screen
     * @param placing the last placing that the player got
     */
    public void addPlacing(int placing) {
        playersPlacings.add(placing);
    }

    /**
     * get player placings
     * @return value
     */
    public List<Integer> getPlayersPlacings() {
        return playersPlacings;
    }

    /**
     * this method is used to call the main menu screen
     */
    public void mainMenuScreenWanted() {
        if (navigator != null) {
            navigator.launchMainScreen(this);
        }
    }
    /**
     * this method is used to call the shop screen
     */
    public void shopScreenWanted() {
        if (navigator != null) {
            navigator.launchShopScreen(this);
        }
    }
    /**
     * this method is used to call the garage screen
     */
    public void garageScreenWanted() {
        if (navigator != null) {
            navigator.launchGarageScreen(this);
        }
    }
    /**
     * this method is used to call the race selection screen
     */
    public void raceSelectionScreenWanted() {
        getRaceService().initRaces();
        if (navigator != null) {
            navigator.launchRaceSelectionScreen(this);
        }
    }
    /**
     * this method is used to call the race progress screen
     */
    public void raceProgressScreenWanted() {
        if (navigator != null) {
            navigator.launchRaceProgressScreen(this);
        }
    }
    /**
     * this method is used to call the race completion screen
     */
    public void raceCompletionScreenWanted() {
        getRaceService().rotateRace(getCurrentRace());
        setRacesRemaining(racesRemaining - 1);
        if (navigator != null) {
            navigator.launchRaceCompletionScreen(this);
        }
    }

    /**
     * get current route
     * @return value
     */
    public Route getCurrentRoute() {
        return currentRoute;
    }

    /**
     * get set curren route
     * @param currentRoute value
     */
    public void setCurrentRoute(Route currentRoute) {
        this.currentRoute = currentRoute;
    }

    /**
     * get player
     * @return value
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * set player
     * @param player value
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * get race remaining
     * @return value
     */
    public int getRacesRemaining() {return racesRemaining;}

    /**
     * get current race
     * @return value
     */
    public Race getCurrentRace() {
        return currentRace;
    }

    /**
     * set current race
     * @param currentRace value
     */
    public void setCurrentRace(Race currentRace) {
        this.currentRace = currentRace;
    }

    /**
     * set season lenght
     * @param seasonLength value
     */
    public void setSeasonLength(int seasonLength) {
        this.seasonLength = seasonLength;
    }

    /**
     * get race service
     * @return value
     */
    public RaceService getRaceService() {
        return raceService;
    }

    /**
     * get car service
     * @return value
     */
    public CarService getCarService() {return carService;}

    /**
     * get shop service
     * @return value
     */
    public CarShopService getShopService() {return carShopService;}

    /**
     * get part shop service
     * @return value
     */
    public PartShopService getPartShopService() {return partShopService;}

    /**
     * get season lenght
     * @return value
     */
    public int getSeasonLength() {
        return seasonLength;
    }

    /**
     * this method is used to start the game as a whole.
     * @param name name of the player
     * @param balance balance of the player depending on difficulty
     * @param ownedCarsList the players owned cars in a list
     * @param difficulty the player selected difficulty
     */
    public void startNewGame(String name, int balance, ArrayList<Car> ownedCarsList, Difficulty difficulty){
        this.difficulty = difficulty;
        Player player = new Player(name, balance, ownedCarsList, difficulty, seasonLength);
        this.seasonLength = getSeasonLength();
        this.racesRemaining = seasonLength;
        this.player = player;
        mainMenuScreenWanted();

    }

    /**
     * get racer list
     * @return racerlist
     */
    public List<RacerStatus> getRacerList() {
        return racerList;
    }

    /**
     * thsi method is called when a race is finished and moves onto the race completion screen
     * then resets all the race data from the last race
     */
    public void raceFinished() {
        raceCompletionScreenWanted();
        resetRaceProgressState();
    }

    /**
     * this method resets alll the data from the last race
     */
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

    /**
     * this method holds the base first and last names and generates a new one each time it is called
     * @return random first and last name
     */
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

    /**
     * this is an important method used to generate the list of the oppoenents in the race
     * depending on how many each race has. it uses the random names.
     * Deopending on the difficulty it also determines what level cars should be picked
     */
    public void generateRacerList() {
        Random rand = new Random();
        //variables
        int numOpponents = currentRace.getNumOpponents();
        List<Car> possibleOppCars = carService.getDefaultCarsList();
        List<Integer> weightedList;

        //update weighted list if the difficulty is rookie or pro
        if (difficulty == Difficulty.ROOKIE){
            weightedList = List.of(3,3,4,4,4,5,5,5,5);
        }
        else{
            weightedList = List.of(0,1,1,2,2,3,3,3,4,4,4,5,5,5,5);
        }
        //loop through the num of opponents and create a new one each time with a random car and name
        for (int i = 0; i < numOpponents; i++){
            String name = getRacerName();
            Car racerCar = possibleOppCars.get(weightedList.get(rand.nextInt(0, weightedList.size())));
            RacerStatus curStatus = new RacerStatus(name, racerCar,
                    0.0, 0.0,
                    Double.parseDouble(racerCar.getSpeed()) * racerCar.getCurrentSpeed().getQualityMeasure(), false);
            racerList.add(curStatus);

        }
    }

    /**
     * used to exit application
     */
    public void onQuitRequested() {
        System.exit(0);
    }



}


