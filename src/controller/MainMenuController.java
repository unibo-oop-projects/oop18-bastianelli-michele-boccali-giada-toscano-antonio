package controller;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
import common.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.User;
import view.MainMenuView;

public class MainMenuController extends EventBusConnection implements MsgEventHandler, Controller {

	private MainMenuView view;
	
	public MainMenuController(EventBus bus) {
		super(bus);
		this.view = new MainMenuView(bus);
		this.view.setTitle(User.getInstance().getUserProfile().getUsername());
		this.view.setCoin(String.valueOf(User.getInstance().getUserData().getCoin()));
		this.view.setScore(String.valueOf(User.getInstance().getUserData().getScore()));
	}
	
	@Override
	public Scene getScene() {
		return view.getScene();
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			switch (msg) {
				case MsgStrings.LEVEL:
					//GameController.getInstance().setLevel(view.getLevel());
					
					getBus().post(new SceneEvent(SceneType.GAME));		
					break;
				case MsgStrings.VOLUME_ON:
					//TODO
					break;
				case MsgStrings.VOLUME_OFF:
					//TODO
					break;
				case MsgStrings.STATISTICS:
					getBus().post(new SceneEvent(SceneType.STATISTICS));
					break;
			}
		}
	}

}
