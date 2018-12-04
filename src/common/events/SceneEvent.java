package common.events;

import enumerators.SceneType;

/**
 * Event that contains a scene from SceneType
 */

public class SceneEvent implements Event {

	private SceneType scene;

	public SceneEvent(final SceneType scene) {
		super();
		this.scene = scene;
	}
	
	public final SceneType getSceneType() {
		return scene;
	}

	public final void setSceneType(final SceneType scene) {
		this.scene = scene;
	}

}
