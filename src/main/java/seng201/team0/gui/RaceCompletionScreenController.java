package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import seng201.team0.CarManager;

public class RaceCompletionScreenController extends ScreenController {
    public RaceCompletionScreenController(CarManager manager) {super(manager);}

    @Override
    protected String getTitle() {return "Race Completion Screen";}
    @Override
    protected String getFxmlFile() {return "/fxml/RaceCompletionScreen.fxml";}

    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabelMenu;

    @FXML
    private Label bankBalenceLabel;

    @FXML
    private Label positionLabel;

    @FXML
    private Label durationLabel;

    @FXML
    private Label numRandomEventsLabel;

    @FXML
    private Label prizeMoneyLabel;

    @FXML
    private Button mainMenuButton;

    @FXML
    private Label raceName;
}
