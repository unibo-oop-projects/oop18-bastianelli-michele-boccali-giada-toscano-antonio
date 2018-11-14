package controller;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import javafx.scene.Scene;
import view.LoginView;

public class LoginController extends EventBusConnection implements Controller {

	private LoginView view;
	
	public LoginController(EventBus bus) {
		super(bus);
		this.view = new LoginView(bus);
	}

	@Override
	public void handelSceneEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			switch (msg) {
				case "":
					break;
			}
		}
	}

	@Override
	public Scene getScene() {
		return this.view.getScene();
	}
}
