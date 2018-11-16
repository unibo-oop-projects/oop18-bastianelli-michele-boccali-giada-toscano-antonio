package controller;

import com.google.common.eventbus.Subscribe;
import common.SceneEvent;

public interface MainController {

	@Subscribe
	public void handelSceneEvent(SceneEvent event);

	public void start();
}
