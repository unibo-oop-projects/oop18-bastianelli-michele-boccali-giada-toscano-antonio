package controller.menu;

import common.CommonStrings;
import common.EventBusConnection;
import common.events.SceneEvent;
import controller.GameController;
import controller.entities.SceneEventHandler;
import enumerators.SceneType;
import javafx.stage.Stage;
import model.CurrentUser;

/**
 * MainController implementation. This class handle SceneEvent.
 */
public class MainControllerImpl extends EventBusConnection implements SceneEventHandler, MainController {

	private Stage stage;
	
	public MainControllerImpl(final Stage stage) {
		super();
		this.stage = stage;
	}

	@Override
	public void handleSceneEvent(SceneEvent event) {
		switch(event.getSceneType()) {
			case LOGIN:
				LoginMenu log = new LoginMenu();
				stage.setScene(log.getScene());
				break;
			case MENU:
				MainMenu menu = new MainMenu();
				stage.setScene(menu.getScene());
				break;
			case GAME:
				GameController.getInstance().init(CurrentUser.getInstance().getUser().getUserData().getCurrentCharacter(), 
						CurrentUser.getInstance().getCurrentLevel());
				stage.setScene(GameController.getInstance().getScene());				
				GameController.getInstance().start();
				break;
			case GAME_MENU:
				PauseMenu gameMenu = new PauseMenu();
				GameController.getInstance().stop();
				stage.setScene(gameMenu.getScene());
				break;
			case STATISTICS:
				StatisticMenu stat = new StatisticMenu();
				stage.setScene(stat.getScene());
				break;
			case SHOP:
				ShopMenu shop = new ShopMenu();
				stage.setScene(shop.getScene());
				break;
			default:
				throw new IllegalAccessError("Scene not present");
			
		}
	}
	
	@Override
	public void start() {
		//MusicPlayerManager.getInstance().getTrack().start();
		getBus().post(new SceneEvent(SceneType.LOGIN));
		stage.setWidth(CommonStrings.WINDOW_WIDTH);
		stage.setHeight(CommonStrings.WINDOW_HEIGHT);
		stage.show();
	}
	
}
