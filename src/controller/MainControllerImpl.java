package controller;

import common.CommonStrings;
import common.SceneEvent;
import enumerators.Level;
import enumerators.PlayerCharacter;
import enumerators.SceneType;
import javafx.stage.Stage;
import model.User;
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
				GameController.getInstance().init(Level.LEVEL_1, User.getInstance().getUserData().getCurrentCharacter());
				stage.setScene(GameView.getInstance().getScene());				
				GameController.getInstance().start();
				
				break;
			case GAME_MENU:
				GameMenuController gameMenu = new GameMenuController();
				//GameController.getInstance().stop();
				stage.setScene(gameMenu.getScene());
				//da modificare come sopra
				GameView.getInstance();
				//GameView.stop();				
				
				break;
			case STATISTICS:
				StatisticsController stat = new StatisticsController();
				stage.setScene(stat.getScene());
				break;
			default:
				break;
			
		}
	}
	
	@Override
	public void start() {
		getBus().post(new SceneEvent(SceneType.LOGIN));
		stage.setWidth(CommonStrings.WINDOW_WIDTH);
		stage.setHeight(CommonStrings.WINDOW_HEIGHT);
		stage.show();
	}
	
}
