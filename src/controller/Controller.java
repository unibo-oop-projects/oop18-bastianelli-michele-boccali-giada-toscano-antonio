package controller;

import javafx.scene.Scene;

/**
 * Generic controller. It must control a view
 */
public interface Controller extends MsgEventHandler {

	/**
	 * @return scene from the view
	 */
	public Scene getScene();
}