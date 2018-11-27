package controller;

import com.google.common.eventbus.Subscribe;

import common.events.SceneEvent;

public interface SceneEventHandler {

	@Subscribe
	public void handleSceneEvent(SceneEvent event);
}
