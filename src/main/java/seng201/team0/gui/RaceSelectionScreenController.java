package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import seng201.team0.CarManager;

public class RaceSelectionScreenController extends ScreenController {
    public RaceSelectionScreenController(CarManager manager) {super(manager);}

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

}


