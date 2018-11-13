package common;

import enumerators.SceneType;

public class SceneEvent implements Event {

	private SceneType scene;

	public SceneEvent(SceneType scene) {
		super();
		this.scene = scene;
	}
	
	public SceneType getScene() {
		return scene;
	}

	public void setScene(SceneType scene) {
		this.scene = scene;
	}

}
