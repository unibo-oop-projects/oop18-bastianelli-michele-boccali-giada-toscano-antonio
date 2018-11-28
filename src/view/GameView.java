package view;

import common.CommonStrings;
import controller.GameController;
import javafx.animation.AnimationTimer;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;

public final class GameView implements View{
	private static GameView instance = null;
	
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
	private GameView() {
		root = new AnchorPane();
		scene = new Scene(root, SCREEN_DIMENSION.getWidth(), SCREEN_DIMENSION.getHeight());
		camera = new Camera();
	}

	/**
	 * Returns the singleton instance and generates a new one if needed.
	 * @return singleton instance
	 */
	public synchronized static GameView getInstance() {
		if (instance == null) {
			instance = new GameView();
		}
		return instance;
	}
	
	/**
	 * Returns the root pane.
	 * @return the root pane
	 */
	public AnchorPane getRoot() {
		return root;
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
