package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.CarManager;

import java.util.List;

public class MainMenuScreenController extends ScreenController {
    public MainMenuScreenController(CarManager manager) {
        super(manager);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/MainMenuScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Main Menu";
    }

    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabel;

    @FXML
    private Label bankBalenceLabel;

    @FXML
    private Button shopButton;

    @FXML
    private Button garageButton;

    @FXML
    private Button raceSelectionButton;

}
