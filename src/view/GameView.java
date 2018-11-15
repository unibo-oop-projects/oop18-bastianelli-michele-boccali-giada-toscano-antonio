package view;

import controller.GameController;
import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.Scene;

public class GameView {
	private static GameView instance = null;
	
	private static final int WIDTH = 500;
	private static final int HEIGHT = 500;
	
	private static Group root;
	private static Camera camera;
	private static Scene scene;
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
		root = new Group();
		scene = new Scene(root, WIDTH, HEIGHT);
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
	
	public static Group getRoot() {
		return root;
	}
	
	public static Camera getCamera() {
		return camera;
	}
	
}
