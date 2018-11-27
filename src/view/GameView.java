package view;

import common.CommonStrings;
import controller.GameController;
import javafx.animation.AnimationTimer;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;

public class GameView implements View{
	private static GameView instance = null;
	
	private static final Dimension2D SCREEN_DIMENSION = new Dimension2D(CommonStrings.WINDOW_HEIGHT, CommonStrings.WINDOW_HEIGHT);

	private AnchorPane root;
	private Camera camera;
	private Scene scene;
	private AnimationTimer animationTimer = new AnimationTimer() {
		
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
	
	public AnchorPane getRoot() {
		return root;
	}
	
	public Camera getCamera() {
		return camera;
	}
	
	@Override
	public Scene getScene() {
		return scene;
	}
	
	public Dimension2D getScreenDimension() {
		return SCREEN_DIMENSION;
	}
	
	public void timerStart() {
		animationTimer.start();
	}
	
	public void timerStop() {
		animationTimer.stop();
	}
	
	public Point2D getCameraPosition() {
		return camera.getCameraPosition();
	}
	
}
