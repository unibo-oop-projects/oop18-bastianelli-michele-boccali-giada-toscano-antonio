package controller;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
import common.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import view.GameMenuView;

public class GameMenuController extends EventBusConnection implements Controller, MsgEventHandler {

	private GameMenuView view;
	
	public GameMenuController(EventBus bus) {
		super(bus);
		view = new GameMenuView(bus);
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			switch (msg) {
				case MsgStrings.RESUME:
					getBus().post(new SceneEvent(SceneType.GAME));	
					break;
				case MsgStrings.VOLUME_ON:
					//TODO
					break;
				case MsgStrings.VOLUME_OFF:
					//TODO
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
