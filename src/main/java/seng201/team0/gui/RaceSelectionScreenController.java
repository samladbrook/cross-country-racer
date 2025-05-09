package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;
import seng201.team0.models.Player;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.ArrayList;
import java.util.List;

public class RaceSelectionScreenController extends ScreenController {


    public RaceSelectionScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }
    protected String getFxmlFile() {return "/fxml/RaceSelectionScreen.fxml";}

    protected String getTitle() {return "Race Selection";}


    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabelMenu;

    @FXML
    private Label bankBalenceLabel;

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
    private ChoiceBox race1RoutesDropDown;

    @FXML
    private ChoiceBox race2RoutesDropDown;

    @FXML
    private ChoiceBox race3RoutesDropDown;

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

    private List<ChoiceBox<Route>> raceChoiceBoxes;

    @FXML
    public void initialize() {
        raceChoiceBoxes = List.of(race1RoutesDropDown, race2RoutesDropDown, race3RoutesDropDown);
        loadGameStats();
    }

    private void loadGameStats() {
        Player player = getGameEngine().getPlayer();
        List<Race> raceList = getGameEngine().getRaceService().getRaces();

        nameLabel.setText(player.getName());
        racesRemainingLabel.setText(String.valueOf(getGameEngine().getRacesRemaining()));
        seasonLengthLabelMenu.setText(String.valueOf(getGameEngine().getSeasonLength()));
        bankBalenceLabel.setText("$" + player.getBalance());

        setRaceDetails(0, raceList.get(0), raceName1Label, hours1Label, entries1Label, prizeMoney1Label,
                distance1Label, fuel1Label, difficulty1Label, race1RoutesDropDown);
        setRaceDetails(1, raceList.get(1), raceName2Label, hours2Label, entries2Label, prizeMoney2Label,
                distance2Label, fuel2Label, difficulty2Label, race2RoutesDropDown);
        setRaceDetails(2, raceList.get(2), raceName3Label, hours3Label, entries3Label, prizeMoney3Label,
                distance3Label, fuel3Label, difficulty3Label, race3RoutesDropDown);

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
    ){
        List<Route> routes = race.getRoutes();

        nameLabel.setText(race.getName());
        hoursLabel.setText(String.valueOf(race.getDurationHours()));
        entriesLabel.setText(String.valueOf(race.getNumOpponents()));
        prizeLabel.setText(String.valueOf(race.getPrizeMoney()));
        routeBox.getItems().setAll(routes.get(0), routes.get(1));
        //setting route dependent labels to default to the first route
        distanceLabel.setText(String.valueOf(routes.getFirst().getDistanceKm()));
        fuelLabel.setText(String.valueOf(routes.getFirst().getFuelStops()));
        difficultyLabel.setText(String.valueOf(routes.getFirst().getDifficultyRating()));
        //continue
    }
}

//public void routeChoiceBoxChanged(
//        ChoiceBox<Route> routeBox,
//        Label distanceLabel,
//        Label fuelLabel,
//        Label difficultyLabel
//){
//    Route selectedRoute = routeBox.getValue();
//    if (selectedRoute != null) {
//        distanceLabel.setText(selectedRoute.getDistanceKm() + " km");
//        fuelLabel.setText(String.valueOf(selectedRoute.getFuelStops()));
//        difficultyLabel.setText(String.valueOf(selectedRoute.getDifficultyRating()));
//    }
//}




