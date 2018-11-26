package controller;

import java.util.Arrays;

import common.MsgEvent;
import common.MsgStrings;
import common.SceneEvent;
import enumerators.Level;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.User;
import view.MainMenuView;

public class MainMenuController extends EventBusConnection implements MsgEventHandler, Controller {

	private MainMenuView view;
	
	public MainMenuController() {
		super();
		this.view = new MainMenuView();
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
			
			Arrays.asList(Level.values()).forEach(e -> {
				if (e.toString().equals(msg)) {
					GameController.getInstance().setLevel(e);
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
