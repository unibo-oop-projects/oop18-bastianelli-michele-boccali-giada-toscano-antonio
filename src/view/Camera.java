package view;

/**
 * Handles the movement of the camera in the game.
 */
import common.CommonStrings;
import javafx.geometry.Point2D;

public class Camera {
	
	private Point2D cameraPosition;
	
	private final static double PIXELS_PER_METER = 50.0; 
	
	public Camera() {
		this.cameraPosition = new Point2D(0, 0);
	}
		
	/**
	 * Converts JBox2D meters to JavaFX pixels.
	 * @param JBox2D meters
	 * @return JavaFX pixels
	 */
	public static double metersToPixels(double meters) {
		return meters * PIXELS_PER_METER;
	}
	
	/**
	 * Converts JavaFX pixels to JBox2D meters.
	 * @param JavaFX pixels
	 * @return JBox2D meters
	 */
	public static double pixelsToMeters(double pixels) {
		return pixels / PIXELS_PER_METER;
	}
	
	/**
	 * Returns the position in camera from the physics position.
	 * @param point in physics
	 * @return point in camera
	 */
	public static Point2D physicsPointToCamera(Point2D physicsPoint) {
		//TODO: implementation
		physicsPoint = physicsPoint.multiply(PIXELS_PER_METER);
		return new Point2D(physicsPoint.getX(), -physicsPoint.getY());
	}
	
	/**
	 * Returns the physics position from the camera position.
	 * @param point in camera
	 * @return point in physics
	 */
	public static Point2D cameraPointToPhysics(Point2D cameraPoint) {
		//TODO: implementation
		return null;
	}
	
	/**
	 * Updates the camera.
	 */
	public void update() {
		//TODO: implementation
	}
	
	public Point2D getCameraPosition() {
		return cameraPosition;
	}
	
	
}

