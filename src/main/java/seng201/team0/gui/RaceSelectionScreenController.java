package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import seng201.team0.GameEngine;
import seng201.team0.models.Difficulty;
import seng201.team0.models.Player;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RaceSelectionScreenController extends ScreenController {


    public RaceSelectionScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }

    protected String getFxmlFile() {
        return "/fxml/RaceSelectionScreen.fxml";
    }

    protected String getTitle() {
        return "Race Selection";
    }


    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabel;

    @FXML
    private Label bankBalanceLabel;

    @FXML
    private Label raceName1Label;

    @FXML
    private Label raceName2Label;

    @FXML
    private Label raceName3Label;

    @FXML
    private Label hours1Label;

    @FXML
    private Label hours2Label;

    @FXML
    private Label hours3Label;

    @FXML
    private Label entries1Label;

    @FXML
    private Label entries2Label;

    @FXML
    private Label entries3Label;

    @FXML
    private Label prizeMoney1Label;

    @FXML
    private Label prizeMoney2Label;

    @FXML
    private Label prizeMoney3Label;

    @FXML
    private ChoiceBox<Route> race1RoutesDropDown;

    @FXML
    private ChoiceBox<Route> race2RoutesDropDown;

    @FXML
    private ChoiceBox<Route> race3RoutesDropDown;

    @FXML
    private Label distance1Label;

    @FXML
    private Label distance2Label;

    @FXML
    private Label distance3Label;

    @FXML
    private Label fuel1Label;

    @FXML
    private Label fuel2Label;

    @FXML
    private Label fuel3Label;

    @FXML
    private Label difficulty1Label;

    @FXML
    private Label difficulty2Label;

    @FXML
    private Label difficulty3Label;

    @FXML
    private Button raceButton;

    @FXML
    private RadioButton race1RadioButton;

    @FXML
    private RadioButton race3RadioButton;

    @FXML
    private RadioButton race2RadioButton;

    @FXML
    private ToggleGroup raceGroup;

    @FXML
    private Label errorMessageLabel;

    private List<ChoiceBox<Route>> raceChoiceBoxes;
    private Race selectedRace;
    private Route selectedRoute;
    private List<Race> raceList = getGameEngine().getRaceService().getVisibleRaces();

    @FXML
    public void initialize() {
        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
        raceChoiceBoxes = List.of(race1RoutesDropDown, race2RoutesDropDown, race3RoutesDropDown);
        loadGameStats();


        race1RoutesDropDown.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            routeChoiceBoxChanged(race1RoutesDropDown, distance1Label, fuel1Label, difficulty1Label);
        });

        race2RoutesDropDown.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            routeChoiceBoxChanged(race2RoutesDropDown, distance2Label, fuel2Label, difficulty2Label);
        });

        race3RoutesDropDown.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            routeChoiceBoxChanged(race3RoutesDropDown, distance3Label, fuel3Label, difficulty3Label);
        });

        raceGroup = new ToggleGroup();
        race1RadioButton.setToggleGroup(raceGroup);
        race2RadioButton.setToggleGroup(raceGroup);
        race3RadioButton.setToggleGroup(raceGroup);

    }



    @FXML
    public void race1RadioButtonClicked(){
        selectedRace = raceList.get(0);
        System.out.println(selectedRace);
        raceButton.setText("Race "+selectedRace.getName());
    }
    @FXML
    public void race2RadioButtonClicked(){
        selectedRace = raceList.get(1);
        System.out.println(selectedRace);

        raceButton.setText("Race "+selectedRace.getName());
    }
    @FXML
    public void race3RadioButtonClicked(){
        selectedRace = raceList.get(2);
        System.out.println(selectedRace);

        raceButton.setText("Race "+selectedRace.getName());
    }

    private void loadGameStats() {
        Player player = getGameEngine().getPlayer();

        setRaceDetails(0, raceList.get(0), raceName1Label, hours1Label, entries1Label, prizeMoney1Label,
                distance1Label, fuel1Label, difficulty1Label, race1RoutesDropDown);
        setRaceDetails(1, raceList.get(1), raceName2Label, hours2Label, entries2Label, prizeMoney2Label,
                distance2Label, fuel2Label, difficulty2Label, race2RoutesDropDown);
        setRaceDetails(2, raceList.get(2), raceName3Label, hours3Label, entries3Label, prizeMoney3Label,
                distance3Label, fuel3Label, difficulty3Label, race3RoutesDropDown);

    }

    @FXML
    public void raceButtonClicked() {
        if (checkValidInputs()){
            if (selectedRoute == null) {
                selectedRoute = selectedRace.getDefualtRoute();
            }
            getGameEngine().setCurrentRace(selectedRace);
            getGameEngine().setCurrentRoute(selectedRoute);
            getGameEngine().generateRacerList();
            getGameEngine().raceProgressScreenWanted();
        }
    }

    @FXML
    private void onBackButtonClicked() {
        getGameEngine().mainMenuScreenWanted();
    }

    private boolean raceSelected() {
        return this.selectedRace != null;
    }

    private boolean checkValidInputs(){
        if(raceSelected()){
            return true;
        }
        else{
            errorMessageLabel.setText("Select a Race!");
            return false;
        }
    }

    private void setRaceDetails(
            int index,
            Race race,
            Label nameLabel,
            Label hoursLabel,
            Label entriesLabel,
            Label prizeLabel,
            Label distanceLabel,
            Label fuelLabel,
            Label difficultyLabel,
            ChoiceBox<Route> routeBox
    ) {
        List<Route> routes = race.getRoutes();

        nameLabel.setText(race.getName());
        hoursLabel.setText(String.valueOf(race.getDurationHours()));
        entriesLabel.setText(String.valueOf(race.getNumOpponents()));
        prizeLabel.setText(String.valueOf(race.getPrizeMoney()));
        routeBox.getItems().setAll(routes.get(0), routes.get(1));
        //setting route dependent labels to default to the first route
        distanceLabel.setText(String.valueOf(routes.getFirst().getDistanceKm()) + " km");
        fuelLabel.setText(String.valueOf(routes.getFirst().getFuelStops()));
        difficultyLabel.setText(String.valueOf(routes.getFirst().getDifficultyRating()));
        //continue
        routeBox.setValue(routes.getFirst());
    }


    public void routeChoiceBoxChanged(
            ChoiceBox<Route> routeBox,
            Label distanceLabel,
            Label fuelLabel,
            Label difficultyLabel
    ) {
        selectedRoute = routeBox.getValue();
        if (selectedRoute != null) {
            distanceLabel.setText(selectedRoute.getDistanceKm() + " km");
            fuelLabel.setText(String.valueOf(selectedRoute.getFuelStops()));
            difficultyLabel.setText(String.valueOf(selectedRoute.getDifficultyRating()));
        }
    }
}



