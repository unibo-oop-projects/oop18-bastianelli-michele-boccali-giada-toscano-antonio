package view;

import controller.GameController;
import controller.menu.Controller;
import javafx.animation.AnimationTimer;
import javafx.collections.ObservableList;
import javafx.geometry.Point2D;
import javafx.scene.Node;

public final class GameView extends GenericView {	
	
	private final Camera camera;
	
	private static final double FRAMERATE = 0.0120f;
	private static final double NANOSTEP = FRAMERATE * 1e9f;
	private long previousTime;
	
	private final AnimationTimer animationTimer = new AnimationTimer() {
		
		@Override
		public void handle(long time) {
			if(handleTick(time)) {
				GameController.getInstance().tick();
			}
		}

		@Override
		public void start() {
			previousTime = 0;
			super.start();
		}

		@Override
		public void stop() {
			previousTime = 0;
			super.stop();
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
	
	/**
	 * Keep the framerate stable according to FRAMERATE 
	 * @param time
	 * 		actual nanoseconds time from AnimationTimer
	 * @return
	 * 		true if the animation timer has to update, false otherwise
	 */
	private boolean handleTick(long time) {
		if (previousTime == 0) {
	        previousTime = time;
	        return true;
	    }
		//Log.add("DIFF: " + String.valueOf(diff));
		//Log.add("STEP: " + String.valueOf(nanoStep));
		if(time > previousTime + NANOSTEP)	{
			previousTime = time;
			return true;
		} else {
			return false;
		}
	}
}
