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

	private final Stage stage;
	private Controller menu;

	public MainControllerImpl(final Stage stage) {
		super();
		this.stage = stage;
	}

	@Override
	public void handleSceneEvent(final SceneEvent event) {
		switch(event.getSceneType()) {
			case LOGIN:
				this.setMenu(new LoginMenu());
				break;
			case MENU:
				this.setMenu(new MainMenu());
				break;
			case GAME:
				GameController.getInstance().init(CurrentUser.getInstance().getUser().getUserData().getCurrentCharacter(), 
						CurrentUser.getInstance().getCurrentLevel());
				this.setMenu(GameController.getInstance());				
				GameController.getInstance().start();
				break;
			case GAME_MENU:
				this.setMenu(new PauseMenu());
				GameController.getInstance().stop();
				break;
			case STATISTICS:
				this.setMenu(new StatisticMenu());
				break;
			case SHOP:
				this.setMenu(new ShopMenu());
				break;
			case END_GAME:
				this.setMenu(new EndGameMenu());
				break;
			default:
				throw new IllegalAccessError("Scene not present");			
		}
		stage.setScene(this.getMenu().getScene());
	}
	
	@Override
	public void start() {
		//MusicPlayerManager.getInstance().getTrack().start();
		getBus().post(new SceneEvent(SceneType.LOGIN));
		stage.setWidth(CommonStrings.WINDOW_WIDTH);
		stage.setHeight(CommonStrings.WINDOW_HEIGHT);
		stage.show();
	}
	
	
	private Controller getMenu() {
		return menu;
	}

	private void setMenu(final Controller menu) {
		this.menu = menu;
	}
	
}
