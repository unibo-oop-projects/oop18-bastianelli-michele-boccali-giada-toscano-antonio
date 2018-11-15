package controller;

import com.google.common.eventbus.EventBus;

import common.Log;
import common.MsgEvent;
import common.MsgStrings;
import common.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.User;
import model.UserProfile;
import view.LoginView;

public class LoginController extends EventBusConnection implements ViewController {

	private LoginView view;
	
	public LoginController(EventBus bus) {
		super(bus);
		this.view = new LoginView(bus);
	}

	@Override
	public void handelMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			switch (msg) {
				case MsgStrings.LOGIN:
					//TODO
					User.getUser().setUser(new UserProfile("ciccio", "pasticcio"), new model.UserData());
					getBus().post(new SceneEvent(SceneType.MENU));
					Log.add("sdfgh");
					break;
				case MsgStrings.REGISTER:
					//TODO
					break;
			}
		}
	}

	@Override
	public Scene getScene() {
		return this.view.getScene();
	}
}
