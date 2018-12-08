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
	private long fps;
	public static final long ONE_SECOND_NS = 1000000000;
	private int maxUpdates = 5;
	private long lastTime = System.nanoTime();
	
	private final AnimationTimer animationTimer = new AnimationTimer() {

		@Override
		public void handle(final long time) {
			GameController.getInstance().tick();
		}
	};

	
	/**
	 * View constructor. Create camera
	 * @param c
	 * 		the controller
	 */
	public GameView(final long fps, final Controller c) {
		super(c);
		Scale scale = new Scale(CommonStrings.SCALING_FACTOR, CommonStrings.SCALING_FACTOR);
		scale.setPivotX(0);
		scale.setPivotY(0);
		getScene().getRoot().getTransforms().setAll(scale);
		this.camera = new Camera();
		this.fps = fps;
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
	
//	
//	/**
//	 * Keep the framerate stable.
//	 * @param time
//	 * 		actual nanoseconds time from AnimationTimer
//	 * @return
//	 * 		true if the animation timer has to update, false otherwise
//	 */
//	private boolean handleTick(final long time) {
//		if (previousTime == 0) {
//	        previousTime = time;
//	        return true;
//	    }
//		Log.add("time: " + String.valueOf(time));
//		Log.add("Prev: " + String.valueOf(previousTime));
//		Log.add("STEP: " + String.valueOf(nanoStep));
//		if (time >= (previousTime + nanoStep))	{
//			previousTime = time;
//			return true;
//		} else {
//			return false;
//		}
//	}
	
	public void render(final long time) {
		long timeDelta = time - lastTime;
//		float timeDeltaSeconds = timeDelta / (float) ONE_SECOND_NS;
		lastTime = time;

		int updateCount = 0;
		while (timeDelta > 0 && (maxUpdates <= 0 || updateCount < maxUpdates)) {
			long updateTimeStep = Math.min(timeDelta, ONE_SECOND_NS / fps);
//			float updateTimeStepSeconds = updateTimeStep / (float) ONE_SECOND_NS;

			GameController.getInstance().tick();
			timeDelta -= updateTimeStep;
			updateCount++;
		}

		final long sleepTime = (ONE_SECOND_NS / fps) - (time - lastTime);
	      if (sleepTime <= 0) {
	    	  return;
	      }
	      long prevTime = System.nanoTime();
	      while (System.nanoTime() - prevTime <= sleepTime) {
	         try {
				Thread.sleep(1);
			} catch (InterruptedException e) {
				e.printStackTrace();
			} 
	      }
	}

}
