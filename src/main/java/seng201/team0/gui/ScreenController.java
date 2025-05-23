package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.GameEngine;

/**
 * Abstract base class for all screen controllers in the game.
 */
public abstract class ScreenController {
    private final GameEngine gameEngine;

    /**
     * initialize the calass and pass game engine
     * @param gameEngine value
     */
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
     * Gets the game engine associated with this screen controller.
     * @return The game engine for this controller
     */
    protected GameEngine getGameEngine() {
        return gameEngine;
    }

    /**
     * Updates the menu bar labels with the current game state, including
     * player name, races remaining, season length, and bank balance
     *
     * @param engine the GameEngine to fetch current state
     * @param nameLabel label to show player name
     * @param racesRemainingLabel label to show number of races left
     * @param seasonLengthLabel label to show total season length
     * @param bankBalanceLabel label to show player's current balance
     */
    protected void updateMenuBar(GameEngine engine,
                                 Label nameLabel,
                                 Label racesRemainingLabel,
                                 Label seasonLengthLabel,
                                 Label bankBalanceLabel) {
        if (nameLabel != null) nameLabel.setText(engine.getPlayer().getName());
        if (racesRemainingLabel != null) racesRemainingLabel.setText("Races Left: " + engine.getRacesRemaining());
        if (seasonLengthLabel != null) seasonLengthLabel.setText("Season Length: " + engine.getSeasonLength());
        if (bankBalanceLabel != null) bankBalanceLabel.setText("Balance: $" + engine.getPlayer().getBalance());
    }
}
