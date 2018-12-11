package test;

import java.util.Optional;

import common.CommonStrings;
import controller.GameController;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Test class to just start the game
 */
public class TestDemo extends Application {

    @Override
    public final void start(final Stage stage) {
        stage.setWidth(CommonStrings.WINDOW_WIDTH * CommonStrings.SCALING_FACTOR);
        stage.setHeight(CommonStrings.WINDOW_HEIGHT * CommonStrings.SCALING_FACTOR);
        stage.setResizable(false);

        GameController.getInstance().setLevel(Level.LEVEL_1);
        GameController.getInstance().initNewGame(PlayerCharacter.TUX, Optional.of(Level.LEVEL_1));
        stage.setScene(GameController.getInstance().getView().getScene());

        GameController.getInstance().resumeGame();

        stage.show();
    }

    public static void main(final String[] args) {
        launch(args);
    }
}
