package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import seng201.team0.GameEngine;

import java.io.IOException;

/**
 * Handles screen navigation for the game application.
 * Responsible for loading and displaying different screens
 */
public class ScreenNavigator {

    private final Stage stage;
    private final BorderPane rootPane;

    /**
     * Constructs a ScreenNavigator with the given JavaFX
     *
     * @param stage the primary stage for the application
     */
    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }
    /**
     * Launches the setup screen.
     *
     * @param gameEngine the shared GameEngine instance
     */
    public void launchSetupScreen(GameEngine gameEngine) {
        ScreenController controller = new SetupScreenController(gameEngine);
        launchScreen(controller);
    }
    /**
     * Launches the main menu screen.
     *
     * @param gameEngine the shared GameEngine instance
     */
    public void launchMainScreen(GameEngine gameEngine) {
        ScreenController controller =  new MainMenuScreenController(gameEngine);
        //when the MainMenuScreenController class is set up this error should disapear
        launchScreen(controller);
    }
    /**
     * Launches the shop screen.
     *
     * @param gameEngine the shared GameEngine instance
     */
    public void launchShopScreen(GameEngine gameEngine) {
        ScreenController controller =  new ShopScreenController(gameEngine);
        launchScreen(controller);
    }
    /**
     * Launches the garage screen.
     *
     * @param gameEngine the shared GameEngine instance
     */
    public void launchGarageScreen(GameEngine gameEngine) {
        ScreenController controller =  new GarageScreenController(gameEngine);
        launchScreen(controller);
    }
    /**
     * Launches the RaceSelection screen.
     *
     * @param gameEngine the shared GameEngine instance
     */
    public void launchRaceSelectionScreen(GameEngine gameEngine) {
        ScreenController controller = new RaceSelectionScreenController(gameEngine);
        launchScreen(controller);
    }

    /**
     * Launches the race progress screen.
     *
     * @param gameEngine the shared GameEngine instance
     */
    public void launchRaceProgressScreen(GameEngine gameEngine) {
        ScreenController controller = new RaceProgressScreenController(gameEngine);
        launchScreen(controller);
    }
    /**
     * Launches the race completion screen.
     *
     * @param gameEngine the shared GameEngine instance
     */
    public void launchRaceCompletionScreen(GameEngine gameEngine) {
        ScreenController controller = new RaceCompletionScreenController(gameEngine);
        launchScreen(controller);
    }
    /**
     * Launches the race finish screen.
     *
     * @param gameEngine the shared GameEngine instance
     */
    public void LaunchFinishScreen(GameEngine gameEngine) {
        ScreenController controller = new FinishScreenController(gameEngine);
        launchScreen(controller);
    }

    private void launchScreen(ScreenController controller) {
        try{
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource(controller.getFxmlFile()));
            // Set a controller factory that returns the given ScreenController.
            // This allows us to have screen controllers that take argument(s) in their constructor.
            setupLoader.setControllerFactory(param -> controller);
            Parent setupParent = setupLoader.load();
            rootPane.setCenter(setupParent);
            stage.setTitle(controller.getTitle());
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}

