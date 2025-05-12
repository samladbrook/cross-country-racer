package seng201.team0.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import seng201.team0.GameEngine;

public class MainMenuScreenController extends ScreenController {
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
    //

    @FXML
    private Button shopButton;

    @FXML
    private Button garageButton;

    @FXML
    private Button raceSelectionButton;

    @FXML
    private Pane anchorPane;

    public void initialize() {
//        So cursor doesn't immediately go to the name text field
        Platform.runLater(() -> anchorPane.requestFocus());

        updateMenuBar(getGameEngine(), nameLabel, racesRemainingLabel, seasonLengthLabel, bankBalanceLabel);

        shopButton.setOnAction(event -> shopButtonClicked());
        garageButton.setOnAction(event -> garageButtonClicked());
        raceSelectionButton.setOnAction(event -> raceSelectionButtonClicked());
    }

    public void shopButtonClicked() {
        getGameEngine().shopScreenWanted();
    }

    public void garageButtonClicked() {
        getGameEngine().garageScreenWanted();
    }

    public void raceSelectionButtonClicked() {
        getGameEngine().raceSelectionScreenWanted();
    }


    @FXML
    public void onShopClicked(){
        getGameEngine().shopScreenWanted();
    }

    @FXML
    public void onGarageClicked(){
        getGameEngine().garageScreenWanted();
    }

    @FXML
    public void onRaceSelectionClicked(){
        getGameEngine().raceSelectionScreenWanted();
    }
}
