package view;

import controller.GameController;
import javafx.animation.AnimationTimer;
import javafx.geometry.Dimension2D;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Circle;

public class GameView {
	private static GameView instance = null;
	
	private static final Dimension2D screenDimension = new Dimension2D(500, 500);
	
	private static AnchorPane root;
	private static Camera camera;
	private static Scene scene;
	private static GameController gameController;
	private static AnimationTimer animationTimer = new AnimationTimer() {
		
		@Override
		public void handle(long time) {
			GameController.tick();			
		}
	};
	
	/**
	 * Private constructor by singleton reference.
	 */
	private GameView() {
		root = new AnchorPane();
		scene = new Scene(root, screenDimension.getHeight(), screenDimension.getWidth());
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
	
	public static AnchorPane getRoot() {
		return root;
	}
	
	public static Camera getCamera() {
		return camera;
	}
	
	public static Scene getScene() {
		return scene;
	}
	
	public static Dimension2D getScreenDimension() {
		return screenDimension;
	}
	
	public static void start() {
		animationTimer.start();
	}
}
