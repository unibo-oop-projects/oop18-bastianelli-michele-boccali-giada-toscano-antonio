package test;

import controller.GameController;
import javafx.application.Application;
import javafx.stage.Stage;
import model.GameModel;
import view.GameView;

public class JumpManiaApp extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		GameView.getInstance();
		GameController.getInstance();
		GameModel.getInstance();
		primaryStage.setScene(GameView.getScene());
		primaryStage.setResizable(false);
		primaryStage.show();
		
		GameView.start();
	}
	
}
