package seng201.team0.gui;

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
}
