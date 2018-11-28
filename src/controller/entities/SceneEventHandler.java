package controller.entities;

import com.google.common.eventbus.Subscribe;

import common.events.SceneEvent;

/**
 * Class to manage SceneEvents from the EventBus
 */
public interface SceneEventHandler {

	/**
	 * Allows to manage SceneEvents from the EventBus
	 * @param event : SceneEvent to be handled
	 */
	@Subscribe
	public void handleSceneEvent(SceneEvent event);
}
