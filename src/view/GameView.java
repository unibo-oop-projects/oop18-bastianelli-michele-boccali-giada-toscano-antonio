package view;

import common.CommonStrings;
import controller.GameController;
import javafx.animation.AnimationTimer;
import javafx.collections.ObservableList;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import view.menu.View;

public final class GameView implements View{	
	private static final Dimension2D SCREEN_DIMENSION = new Dimension2D(CommonStrings.WINDOW_HEIGHT, CommonStrings.WINDOW_HEIGHT);

	private final AnchorPane root;
	private final Camera camera;
	private final Scene scene;
	private final AnimationTimer animationTimer = new AnimationTimer() {
		
		@Override
		public void handle(long time) {
			GameController.getInstance().tick();
		}
	};
	
	/**
	 * Private constructor by singleton reference.
	 */
	public GameView() {
		root = new AnchorPane();
		scene = new Scene(root, SCREEN_DIMENSION.getWidth(), SCREEN_DIMENSION.getHeight());
		camera = new Camera();
	}
	
	/**
	 * Returns the children of the root of the scene
	 * @return the ObservableList of the root nodes.
	 */
	public ObservableList<Node> getRootNodes() {
		return root.getChildren();
	}
	
	/**
	 * Returns the game camera.
	 * @return the game camera.
	 */
	public Camera getCamera() {
		return camera;
	}
	
	@Override
	public Scene getScene() {
		return scene;
	}
	
	public Dimension2D getDimension() {
		return SCREEN_DIMENSION;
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
