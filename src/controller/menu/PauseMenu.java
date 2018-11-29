package controller.menu;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import utils.MusicPlayerManager;
import view.menu.GameMenuView;

/**
 * The game menu controller. This class create and handle the GameMenuView.
 */
public class PauseMenu extends EventBusConnection implements Controller {

	private GameMenuView view;
	
	public PauseMenu() {
		super();
		view = new GameMenuView();
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			switch (msg) {
				case MsgStrings.RESUME:
					getBus().post(new SceneEvent(SceneType.GAME));
					getBus().unregister(view);
					getBus().unregister(this);
					break;
				case MsgStrings.SWITCH_AUDIO_MODE:
					MusicPlayerManager.getInstance().getTrack().switchAudioMode();
					break;
				case MsgStrings.MENU:
					getBus().post(new SceneEvent(SceneType.MENU));
					getBus().unregister(view);
					getBus().unregister(this);
					break;
			}
		}
	}


	@Override
	public Scene getScene() {
		return view.getScene();
	}

}
