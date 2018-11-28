package controller.menu;

import javafx.scene.Scene;

/**
 * Generic controller. It must control a view
 */
public interface Controller extends MsgEventListener {

	/**
	 * @return scene from the view
	 */
	public Scene getScene();
}