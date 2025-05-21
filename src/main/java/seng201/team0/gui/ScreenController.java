package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;

public abstract class ScreenController {
    private final GameEngine gameEngine;

    protected ScreenController(final GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    /**
     * Gets the FXML file that will be loaded for this controller.
     *
     * @return The full path to the FXML file for this controller
     */
    protected abstract String getFxmlFile();
    /**
     * Gets the screen title for this controller.
     *
     * @return The title to be displayed for this screen
     */
    protected abstract String getTitle();
    /**
     * Gets the rocket manager associated with this screen controller.
     * @return The rocket manager for this controller
     */
    protected GameEngine getGameEngine() {
        return gameEngine;
    }

    protected void updateMenuBar(GameEngine engine,
                                 Label nameLabel,
                                 Label racesRemainingLabel,
                                 Label seasonLengthLabel,
                                 Label bankBalanceLabel) {
        //System.out.println(engine.getPlayer().getName());
        //System.out.println(nameLabel);
        if (nameLabel != null) nameLabel.setText(engine.getPlayer().getName());
        if (racesRemainingLabel != null) racesRemainingLabel.setText("Races Left: " + engine.getRacesRemaining());
        System.out.println("HEREREEEE" + seasonLengthLabel);
        if (seasonLengthLabel != null) seasonLengthLabel.setText("Season Length: " + engine.getSeasonLength());
        if (bankBalanceLabel != null) bankBalanceLabel.setText("Balance: $" + engine.getPlayer().getBalance());
    }
}
