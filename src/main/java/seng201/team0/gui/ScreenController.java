package seng201.team0.gui;

import seng201.team0.CarManager;

public abstract class ScreenController {
    private final CarManager carManager;

    protected ScreenController(final CarManager carManager) {
        this.carManager = carManager;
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
    protected CarManager getCarManager() {
        return carManager;
    }
}
