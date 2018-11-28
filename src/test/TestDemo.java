package test;

import common.CommonStrings;
import controller.GameController;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.application.Application;
import javafx.stage.Stage;
import view.GameView;

/**
 * Test class to just start the game
 */
public class TestDemo extends Application {

	@Override
	public void start(Stage stage) {
		stage.setWidth(CommonStrings.WINDOW_WIDTH);
		stage.setHeight(CommonStrings.WINDOW_HEIGHT);
		stage.setResizable(false);
		
		GameController.getInstance().setLevel(Level.LEVEL_1);
		GameController.getInstance().init(PlayerCharacter.TUX, Level.LEVEL_1);
		stage.setScene(GameController.getInstance().getScene());
		GameController.getInstance().start();
		
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
