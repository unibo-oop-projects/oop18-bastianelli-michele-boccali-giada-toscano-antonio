package controller;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import view.GameMenuView;

public class GameMenuController extends EventBusConnection implements Controller, MsgEventHandler {

	private GameMenuView view;
	
	public GameMenuController() {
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
					break;
				case MsgStrings.SWITCH_AUDIO_MODE:
					MusicPlayerManager.getInstance().getTrack().switchAudioMode();
					break;
				case MsgStrings.MENU:
					getBus().post(new SceneEvent(SceneType.MENU));
					break;
			}
		}
	}


	@Override
	public Scene getScene() {
		return view.getScene();
	}

}
