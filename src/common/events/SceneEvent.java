package common.events;

import enumerators.SceneType;

public class SceneEvent implements Event {

	private SceneType scene;

	public SceneEvent(SceneType scene) {
		super();
		this.scene = scene;
	}
	
	public SceneType getSceneType() {
		return scene;
	}

	public void setSceneType(SceneType scene) {
		this.scene = scene;
	}

}
