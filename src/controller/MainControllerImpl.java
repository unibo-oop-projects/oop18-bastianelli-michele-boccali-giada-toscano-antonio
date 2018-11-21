package controller;

import com.google.common.eventbus.EventBus;

import common.CommonStrings;
import common.SceneEvent;
import enumerators.SceneType;
import javafx.stage.Stage;
import model.GameModel;
import view.GameView;

public class MainControllerImpl implements SceneEventHandler, MainController {

	private Stage stage;
	private EventBus bus;
	
	public MainControllerImpl(Stage stage) {
		super();
		this.stage = stage;
		bus = new EventBus();
		bus.register(this);
	}

	@Override
	public void handleSceneEvent(SceneEvent event) {
		switch(event.getSceneType()) {
			case LOGIN:
				LoginController log = new LoginController(bus);
				stage.setScene(log.getScene());
				break;
			case MENU:
				MainMenuController menu = new MainMenuController(bus);
				stage.setScene(menu.getScene());
				break;
			case GAME:
				//Da modificare assolutamente!!
				GameView.getInstance();
				GameController.getInstance();
				GameModel.getInstance();
				stage.setScene(GameView.getScene());				
				GameView.start();
				
				//stage.setScene(GameController.getInstance().getScene());
				//GameController.getInstance().start();
				break;
			case GAME_MENU:
				GameMenuController gameMenu = new GameMenuController(bus);
				//GameController.getInstance().stop();
				stage.setScene(gameMenu.getScene());
				//da modificare come sopra
				GameView.getInstance();
				//GameView.stop();				
				
				break;
			case STATISTICS:
				StatisticsController stat = new StatisticsController(bus);
				stage.setScene(stat.getScene());
				break;
			default:
				break;
			
		}
	}
	
	@Override
	public void start() {
		bus.post(new SceneEvent(SceneType.LOGIN));
		stage.setWidth(CommonStrings.WINDOW_WIDTH);
		stage.setHeight(CommonStrings.WINDOW_HEIGHT);
		stage.show();
	}
	
}
