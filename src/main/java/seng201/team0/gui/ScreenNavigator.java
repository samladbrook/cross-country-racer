package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import seng201.team0.GameEngine;

import java.io.IOException;

public class ScreenNavigator {

    private final Stage stage;
    private final BorderPane rootPane;

    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }

    public void launchSetupScreen(GameEngine gameEngine) {
        ScreenController controller = new SetupScreenController(gameEngine);
        launchScreen(controller);
    }

    public void launchMainScreen(GameEngine gameEngine) {
        ScreenController controller =  new MainMenuScreenController(gameEngine);
        //when the MainMenuScreenController class is set up this error should disapear
        launchScreen(controller);
    }

    public void launchShopScreen(GameEngine gameEngine) {
        ScreenController controller =  new ShopScreenController(gameEngine);
        launchScreen(controller);
    }

    public void launchGarageScreen(GameEngine gameEngine) {
        ScreenController controller =  new GarageScreenController(gameEngine);
        launchScreen(controller);
    }

    public void launchRaceSelectionScreen(GameEngine gameEngine) {
        ScreenController controller = new RaceSelectionScreenController(gameEngine);
        launchScreen(controller);
    }

    public void launchRaceProgressScreen(GameEngine gameEngine) {
        ScreenController controller = new RaceProgressScreenController(gameEngine);
        launchScreen(controller);
    }
    public void launchRaceCompletionScreen(GameEngine gameEngine) {
        ScreenController controller = new RaceCompletionScreenController(gameEngine);
        launchScreen(controller);
    }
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

