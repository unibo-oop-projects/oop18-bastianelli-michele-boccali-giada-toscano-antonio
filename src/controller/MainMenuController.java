package controller;

import java.util.Arrays;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import enumerators.Level;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.UserOne;
import view.MainMenuView;

public class MainMenuController extends EventBusConnection implements MsgEventHandler, Controller {

	private MainMenuView view;
	
	public MainMenuController() {
		super();
		this.view = new MainMenuView();
		this.view.setTitle(UserOne.getInstance().getUser().getUserProfile().getUsername());
		this.view.setCoin(String.valueOf(UserOne.getInstance().getUser().getUserData().getCoin()));
		this.view.setScore(String.valueOf(UserOne.getInstance().getUser().getUserData().getScore()));
	}
	
	@Override
	public Scene getScene() {
		return view.getScene();
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			Arrays.asList(Level.values()).forEach(e -> {
				if (e.toString().equals(msg)) {
					UserOne.getInstance().getUser().getUserData().setLevel(e);
					getBus().post(new SceneEvent(SceneType.GAME));
				}
			});
			
			switch (msg) {
				case MsgStrings.SWITCH_AUDIO_MODE:
					MusicPlayerManager.getInstance().getTrack().switchAudioMode();
					break;
				case MsgStrings.STATISTICS:
					getBus().post(new SceneEvent(SceneType.STATISTICS));
					break;
			}
		}
	}

}
