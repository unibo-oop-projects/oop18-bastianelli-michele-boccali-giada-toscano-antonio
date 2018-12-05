package view;


import java.util.Iterator;
import java.util.function.Consumer;

import com.google.common.util.concurrent.Service.Listener;

import common.CommonStrings;
import common.EventBusConnection;
import common.Log;
import common.events.UpdateEvent;
import controller.GameController;
import controller.entities.Entity;
import controller.entities.Platform;
import javafx.geometry.Point2D;
import javafx.scene.Node;

/**
 * Handles the movement of the camera in the game. It also handles conversion between JavaFX coordinates and JBox2D coordinates
 */
public class Camera extends EventBusConnection {

	private static Point2D cameraPosition = new Point2D(0, 0);
		
	private final static double CAMERA_THRESHOLD = CommonStrings.WINDOW_HEIGHT / 2;
	private final static Point2D CAMERA_MOVEMENT = new Point2D(0, 2.0);
	
	private double yDifference = 0;
	private double lastY = 0;

	private boolean listener;

	
	/**
	 * Constructor for the camera.
	 */
	public Camera() {
		super();
		
	}
	
	/**
	 * Returns the position in the view from the view position.
	 * @param viewPoint - point in physics
	 * @return point in view
	 */
	public static Point2D viewPointToCamera(final Point2D viewPoint) {
		return new Point2D(viewPoint.getX() + cameraPosition.getX(), viewPoint.getY() + cameraPosition.getY());
	}
	
	/**
	 * Returns the view position from the camera position.
	 * @param cameraPoint - point in view
	 * @return point in view
	 */
	public static Point2D cameraPointToView(final Point2D cameraPoint) {
		return new Point2D(cameraPoint.getX() - cameraPosition.getX(), cameraPoint.getY() - cameraPosition.getY());	
		
	}

	
	/**
	 * Updates the camera.
	 */
	public void update() {
		double y = GameController.getInstance().getGameModel().getPlayer().getViewPosition().getY();
		if (lastY == 0) {
			lastY = y;
		} else {
			yDifference = y - lastY;
			lastY = y;
		}
		if (yDifference > 2) {
			yDifference = 2;
		}
		if (yDifference < 0) {
			yDifference = 0;
		}
		
		Log.add("Y = " + yDifference);
		if (y > CAMERA_THRESHOLD) {
			//Log.add("update");
			cameraPosition = cameraPosition.add(0, yDifference);
			Iterator<Platform> iterator = GameController.getInstance().getGameModel().getPlatformSet().iterator();
			while (iterator.hasNext()) {
				Platform p = iterator.next();
				p.updateEntity();
			}
			Iterator<Entity> iterator2 = GameController.getInstance().getGameModel().getEntities().iterator();
			while (iterator2.hasNext()) {
				Entity entity = iterator2.next();
				entity.updateEntity();
			}

		}
		
	}


	/**
	 * Returns the actual camera position.
	 * @return camera position
	 */
	public Point2D getCameraPosition() {
		return cameraPosition;
	}
	
	
}

