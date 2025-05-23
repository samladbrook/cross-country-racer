package seng201.team0.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import seng201.team0.GameEngine;

/**
 * Controller for the Main Menu Screen
 * Class Displays the menu bar, Shop button, Garage button, Race Selection button
 */
public class MainMenuScreenController extends ScreenController {
    /**
     * Constructor for GarageScreenController
     * @param gameEngine gets passed through
     */
    public MainMenuScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/MainMenuScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Main Menu";
    }

    //code for menu bar
    @FXML
    private Label nameLabel;

    @FXML
    private Label racesRemainingLabel;

    @FXML
    private Label seasonLengthLabel;

    @FXML
    private Label bankBalanceLabel;

    @FXML
    private Button shopButton;

    @FXML
    private Button garageButton;

    @FXML
    private Button raceSelectionButton;

    @FXML
    private Pane anchorPane;

    /**
     * Initialize method
     * Refreshes menu bar
     */
    public void initialize() {
//        So cursor doesn't immediately go to the name text field
        Platform.runLater(() -> anchorPane.requestFocus());

        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);
    }


    /**
     * Method tells Game Engine to display Shop Screen page
     */
    @FXML
    public void onShopClicked(){
        getGameEngine().shopScreenWanted();
    }

    /**
     * Method tells Game Engine to display Garage Screen page
     */
    @FXML
    public void onGarageClicked(){
        getGameEngine().garageScreenWanted();
    }

    /**
     * Method tells Game Engine to display Race Selection Screen page
     */
    @FXML
    public void onRaceSelectionClicked(){
        getGameEngine().raceSelectionScreenWanted();
    }
}
