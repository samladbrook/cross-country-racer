package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import seng201.team0.GameEngine;

public class ShopScreenController extends ScreenController{
    public ShopScreenController(GameEngine gameEngine) {
        super(gameEngine);
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/ShopScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Shop";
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
    private Button mainMenuButton;

    @FXML
    private Button car1Button;

    @FXML
    private Button car2Button;

    @FXML
    private Button car3Button;

    @FXML
    private Button car4Button;

    @FXML
    private Button car5Button;

    @FXML
    private Button car6Button;

    @FXML
    private Button car1ActionButton;

    @FXML
    private Button car2ActionButton;

    @FXML
    private Button car3ActionButton;

    @FXML
    private Button car4ActionButton;

    @FXML
    private Button car5ActionButton;

    @FXML
    private Button car6ActionButton;

    @FXML
    private Label priceLabel;

    @FXML
    private Label speedLabel;

    @FXML
    private Label handlingLabel;

    @FXML
    private Label reliabilityLabel;

    @FXML
    private Label fuelLabel;

    @FXML
    private Label costLabel;

    @FXML
    private Button buyPartsButton;

    @FXML
    private Button sellPartsButton;

    @FXML
    private Tab tiresTab;

    @FXML
    private Tab brakesTab;

    @FXML
    private Tab suspensionTab;

    @FXML
    private CheckBox tiresGoodCheckBox;

    @FXML
    private CheckBox tiresGreatCheckBox;

    @FXML
    private CheckBox tiresBadCheckBox;

    @FXML
    private CheckBox brakesGoodCheckBox;

    @FXML
    private CheckBox brakesGreatCheckBox;

    @FXML
    private CheckBox brakesBadCheckBox;

    @FXML
    private CheckBox suspensionGoodCheckBox;

    @FXML
    private CheckBox suspensionGreatCheckBox;

    @FXML
    private CheckBox suspensionBadCheckBox;




}
