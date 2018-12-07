package view;

import common.CommonStrings;
import common.Log;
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
	private double nanoStep;
	private long previousTime;
	private float framerate;
	
	private final AnimationTimer animationTimer = new AnimationTimer() {

		@Override
		public void handle(final long time) {
//			if (handleTick(time)) {
//				Log.add("true++++++++++++");
				GameController.getInstance().tick();
//			}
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
	public GameView(final float framerate, final Controller c) {
		super(c);
		Scale scale = new Scale(CommonStrings.SCALING_FACTOR, CommonStrings.SCALING_FACTOR);
		scale.setPivotX(0);
		scale.setPivotY(0);
		
		getScene().getRoot().getTransforms().setAll(scale);
		this.camera = new Camera();
		this.framerate = framerate;
		
		//applicare moltiplicatori o divisori per stabilizzare framerate
		nanoStep = framerate;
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
	 * Keep the framerate stable.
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
		Log.add("time: " + String.valueOf(time));
		Log.add("Prev: " + String.valueOf(previousTime));
		Log.add("STEP: " + String.valueOf(nanoStep));
		if (time >= (previousTime + nanoStep))	{
			previousTime = time;
			return true;
		} else {
			return false;
		}
	}
}
