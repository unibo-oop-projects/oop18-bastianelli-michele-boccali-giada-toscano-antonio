package controller;

import com.google.common.eventbus.Subscribe;

import common.SceneEvent;
import javafx.scene.Scene;

public interface Controller {

	public Scene getScene();

	@Subscribe
	public void handelSceneEvent(SceneEvent scene);
}
