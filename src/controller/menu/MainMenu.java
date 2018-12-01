package controller.menu;

import java.util.Arrays;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import enumerators.Level;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.CurrentUser;
import utils.MusicPlayerManager;
import view.menu.MainMenuView;

/**
 * The main menu controller class. This class create the MainMenuView.
 */
public class MainMenu extends EventBusConnection implements Controller {

	private MainMenuView view;
	
	public MainMenu() {
		super();
		this.view = new MainMenuView();
		this.view.setTitle(CurrentUser.getInstance().getUser().getUserProfile().getUsername());
		this.view.setCoin(String.valueOf(CurrentUser.getInstance().getUser().getUserData().getCoin()));
		this.view.setScore(String.valueOf(CurrentUser.getInstance().getUser().getUserData().getScore()));
	}
	
	@Override
	public Scene getScene() {
		return view.getScene();
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass())) {
			String msg = event.getMsg();
			
			Arrays.asList(Level.values()).forEach(e -> {
				if (e.toString().equals(msg)) {
					CurrentUser.getInstance().setCurrentLevel(e);
					getBus().post(new SceneEvent(SceneType.GAME));
					getBus().unregister(view);
					getBus().unregister(this);
				}
			});
			
			switch (msg) {
				case MsgStrings.SWITCH_AUDIO_MODE:
					MusicPlayerManager.getInstance().getTrack().switchAudioMode();
					break;
				case MsgStrings.STATISTICS:
					getBus().post(new SceneEvent(SceneType.STATISTICS));
					getBus().unregister(view);
					getBus().unregister(this);
					break;
				case MsgStrings.SHOP:
					getBus().post(new SceneEvent(SceneType.SHOP));
					getBus().unregister(view);
					getBus().unregister(this);
					break;
					
			}
		}
	}

}
