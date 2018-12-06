package view;

import common.CommonStrings;
import controller.GameController;
import controller.menu.Controller;
import javafx.animation.AnimationTimer;
import javafx.collections.ObservableList;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.transform.Scale;

/**
 * View of the game.
 */
public final class GameView extends GenericView {

	private final Camera camera;
	
	private static final double FRAMERATE = 0.0120f;
	private static final double NANOSTEP = FRAMERATE * 1e9f;
	private long previousTime;
	
	private final AnimationTimer animationTimer = new AnimationTimer() {

		@Override
		public void handle(final long time) {
			if (handleTick(time)) {
				GameController.getInstance().tick();
			}
		}
		//controllare se funziona senza prima di eliminare
//
//		@Override
//		public void start() {
//			previousTime = 0;
//			super.start();
//		}
//
//		@Override
//		public void stop() {
//			previousTime = 0;
//			super.stop();
//		}
	};
	
	/**
	 * View constructor. Create camera
	 * @param c
	 * 		the controller
	 */
	public GameView(final Controller c) {
		super(c);
		Scale scale = new Scale(CommonStrings.SCALING_FACTOR, CommonStrings.SCALING_FACTOR);
		scale.setPivotX(0);
		scale.setPivotY(0);
		
		getScene().getRoot().getTransforms().setAll(scale);
		camera = new Camera();
	}
	
	/**
	 * Returns the children of the root of the scene.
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
	 * Starts the animationTimer.
	 */
	public void timerStart() {
		animationTimer.start();
	}
	
	/**
	 * Stops the animationTimer.
	 */
	public void timerStop() {
		animationTimer.stop();
	}
	
	/**
	 * Returns the camera position.
	 * @return the camera position
	 */
	public Point2D getCameraPosition() {
		return camera.getCameraPosition();
	}
	
	/**
	 * Keep the framerate stable according to FRAMERATE.
	 * @param time
	 * 		actual nanoseconds time from AnimationTimer
	 * @return
	 * 		true if the animation timer has to update, false otherwise
	 */
	private boolean handleTick(final long time) {
		if (previousTime == 0) {
	        previousTime = time;
	        return true;
	    }
		//Log.add("DIFF: " + String.valueOf(diff));
		//Log.add("STEP: " + String.valueOf(nanoStep));
		if (time > (previousTime + NANOSTEP))	{
			previousTime = time;
			return true;
		} else {
			return false;
		}
	}
}
