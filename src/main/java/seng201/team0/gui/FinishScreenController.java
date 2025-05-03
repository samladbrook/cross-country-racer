package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import seng201.team0.CarManager;

public class FinishScreenController extends ScreenController {
    public FinishScreenController(CarManager manager) {super(manager);}

    @Override
    protected String getTitle() { return "Finish Screen"; }
    @Override
    protected String getFxmlFile() {return "/fxml/FinishScreen.fxml";}

    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabelMenu;

    @FXML
    private Label bankBalenceLabel;

    @FXML
    private Label seasonLengthLabel;

    @FXML
    private Label racesLabel;

    @FXML
    private Label averagePlacingLabel;

    @FXML
    private Label totalPrizeMoneyLabel;

    @FXML
    private Button quitButton;

    @FXML
    private ProgressBar raceProgressBar;

    @FXML
    private Label eventLabel;

    @FXML
    private Button yesButton;

    @FXML
    private Button noButton;
}
