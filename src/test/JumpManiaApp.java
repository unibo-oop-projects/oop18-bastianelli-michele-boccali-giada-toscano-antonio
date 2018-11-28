package test;

import controller.menu.MainControllerImpl;
import javafx.application.Application;
import javafx.stage.Stage;

public class JumpManiaApp extends Application {
	
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		MainControllerImpl startController = new MainControllerImpl(primaryStage);
		startController.start();
	}
	
}
