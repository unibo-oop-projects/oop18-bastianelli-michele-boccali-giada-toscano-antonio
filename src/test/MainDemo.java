package controller;

import javafx.application.Application;
import javafx.stage.Stage;
import view.GameView;

public class MainDemo extends Application {

	@Override
	public void start(Stage primaryStage) {
		GameController.getInstance();
		GameView.getInstance();
		primaryStage.setScene(GameView.getScene());
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
