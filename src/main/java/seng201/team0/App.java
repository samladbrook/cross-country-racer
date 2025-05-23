package seng201.team0;

import seng201.team0.gui.FXAppEntry;

/**
 * app class
 */
public class App {

    /**
     * app contructor
     */
    public App(){

    }
    /**
     * Entry point which runs the javaFX application
     * Due to how JavaFX works we must call MainWindow.launchWrapper() from here,
     * trying to run MainWindow itself will cause an error
     * @param args program arguments from command line
     */
    public static void main(String[] args) {
        FXAppEntry.launch(FXAppEntry.class, args);
    }
}
