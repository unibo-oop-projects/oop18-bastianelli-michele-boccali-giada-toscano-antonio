package view;

import controller.GameController;
import controller.menu.Controller;
import javafx.animation.AnimationTimer;
import javafx.collections.ObservableList;
import javafx.geometry.Point2D;
import javafx.scene.Node;

public final class GameView extends GenericView {	
	
	private final Camera camera;
	private final AnimationTimer animationTimer = new AnimationTimer() {
		
		@Override
		public void handle(final long time) {
			GameController.getInstance().tick();
		}
	};
	
	/**
	 * View constructor. Create camera
	 */
	public GameView(final Controller c) {
		super(c);
		camera = new Camera();
	}
	
	/**
	 * Returns the children of the root of the scene
	 * @return the ObservableList of the root nodes.
	 */
	public ObservableList<Node> getRootNodes() {
		return super.getAnchorPane().getChildren();
	}
	
	/**
	 * Returns the game camera.
	 * @return the game camera.
	 */
	public Camera getCamera() {
		return camera;
	}
	
	/**
	 * Starts the animationTimer
	 */
	public void timerStart() {
		animationTimer.start();
	}
	
	/**
	 * Stops the animationTimer
	 */
	public void timerStop() {
		animationTimer.stop();
	}
	
	/**
	 * Returns the camera position
	 * @return the camera position
	 */
	public Point2D getCameraPosition() {
		return camera.getCameraPosition();
	}
	
}
