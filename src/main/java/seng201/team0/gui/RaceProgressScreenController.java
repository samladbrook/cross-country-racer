package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;

public class RaceProgressScreenController extends ScreenController {
    public RaceProgressScreenController(GameEngine manager) {super(manager);}

    @Override
    protected String getTitle() {return "Race Progress Screen";}

    @Override
    protected String getFxmlFile(){return "/fxml/RaceProgressScreen.fxml";}

    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabelMenu;

    @FXML
    private Label bankBalenceLabel;
}
