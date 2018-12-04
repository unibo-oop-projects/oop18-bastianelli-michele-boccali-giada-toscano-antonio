package view;


import common.CommonStrings;
import common.Log;
import javafx.geometry.Point2D;

/**
 * Handles the movement of the camera in the game. It also handles conversion between JavaFX coordinates and JBox2D coordinates
 */
public class Camera {

	private static Point2D cameraPosition;
		
	/**
	 * Constructor for the camera.
	 */
	public Camera() {
		Camera.cameraPosition = new Point2D(0,0);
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
		//TODO: implementation.
	}
	
	/**
	 * Returns the actual camera position.
	 * @return camera position
	 */
	public Point2D getCameraPosition() {
		return cameraPosition;
	}
	
	
}

