package test;

import com.google.common.eventbus.EventBus;

import controller.LoginController;
import javafx.application.Application;
import javafx.stage.Stage;

public class JumpManiaApp extends Application {
	
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {

		EventBus e = new EventBus();
		LoginController c = new LoginController(e);
		
		primaryStage.setScene(c.getScene());
		primaryStage.show();
	}
	
}
