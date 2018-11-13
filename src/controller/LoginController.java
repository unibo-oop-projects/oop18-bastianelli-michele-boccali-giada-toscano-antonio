package controller;

import common.SceneEvent;
import javafx.scene.Scene;
import view.LoginView;

public class LoginController implements Controller {

	private LoginView view;
	
	public LoginController() {
		super();
		this.view = new LoginView();
	}

	@Override
	public void handelSceneEvent(SceneEvent scene) {
		// TODO Auto-generated method stub
	}

	@Override
	public Scene getScene() {
		return this.view.getScene();
	}
}
