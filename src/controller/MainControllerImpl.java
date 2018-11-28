package controller;

import common.CommonStrings;
import common.EventBusConnection;
import common.events.SceneEvent;
import enumerators.SceneType;
import javafx.stage.Stage;
import model.UserOne;
import view.GameView;

public class MainControllerImpl extends EventBusConnection implements SceneEventHandler, MainController {

	private Stage stage;
	
	public MainControllerImpl(Stage stage) {
		super();
		this.stage = stage;
	}

	@Override
	public void handleSceneEvent(SceneEvent event) {
		switch(event.getSceneType()) {
			case LOGIN:
				LoginController log = new LoginController();
				stage.setScene(log.getScene());
				break;
			case MENU:
				MainMenuController menu = new MainMenuController();
				stage.setScene(menu.getScene());
				break;
			case GAME:
				GameController.getInstance().init(UserOne.getInstance().getUser().getUserData().getCurrentCharacter(), 
						UserOne.getInstance().getUser().getUserData().getLevel());
				stage.setScene(GameController.getInstance().getScene());				
				GameController.getInstance().start();
				break;
			case GAME_MENU:
				GameMenuController gameMenu = new GameMenuController();
				GameController.getInstance().stop();
				stage.setScene(gameMenu.getScene());
				break;
			case STATISTICS:
				StatisticsController stat = new StatisticsController();
				stage.setScene(stat.getScene());
				break;
			
		}
	}
	
	@Override
	public void start() {
		MusicPlayerManager.getInstance().getTrack().start();
		getBus().post(new SceneEvent(SceneType.LOGIN));
		stage.setWidth(CommonStrings.WINDOW_WIDTH);
		stage.setHeight(CommonStrings.WINDOW_HEIGHT);
		stage.show();
	}
	
}
