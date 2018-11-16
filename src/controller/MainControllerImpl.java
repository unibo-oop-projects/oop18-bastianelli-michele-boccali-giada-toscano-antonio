package controller;

import com.google.common.eventbus.EventBus;

import common.Log;
import common.SceneEvent;
import enumerators.SceneType;
import javafx.stage.Stage;

public class MainControllerImpl implements MainController {

	private Stage stage;
	private EventBus bus;
	
	public MainControllerImpl(Stage stage) {
		super();
		this.stage = stage;
		bus = new EventBus();
		bus.register(this);
	}

	@Override
	public void handelSceneEvent(SceneEvent event) {
		switch(event.getSceneType()) {
			case LOGIN:
				LoginController log = new LoginController(bus);
				stage.setScene(log.getScene());
				break;
			case MENU:
				MainMenuController menu = new MainMenuController(bus);
				stage.setScene(menu.getScene());

				Log.add("fghj");
				break;
			case GAME:
				
				break;
			case GAME_MENU:
				
				break;
			default:
				break;
			
		}
	}
	
	@Override
	public void start() {
		bus.post(new SceneEvent(SceneType.LOGIN));
		stage.show();
	}
	
}
