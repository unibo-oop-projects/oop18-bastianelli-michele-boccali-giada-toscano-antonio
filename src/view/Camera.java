package view;

import common.CommonStrings;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

public class Camera {
	
	private Dimension2D screenSize;
	private Point2D cameraPosition;
	
	public Camera() {
		this.screenSize = new Dimension2D(CommonStrings.WINDOW_WIDTH, CommonStrings.WINDOW_HEIGHT);
		this.cameraPosition = new Point2D(0, 0);
	}
		
	public static double metersToPixels(double meters) {
		//TODO: implementation
		return 0.0;
	}
	
	public static double pixelsToMeters(double pixels) {
		//TODO: implementation
		return 0.0;
	}
	
	public static Point2D physicsPointToCamera(Point2D physicPoint) {
		//TODO: implementation
		return null;
	}
	
	public static Point2D cameraPointToPhysics(Point2D physicPoint) {
		//TODO: implementation
		return null;
	}
	
	public void update() {
		//TODO: implementation
	}
	
	public Point2D getCameraPosition() {
		return cameraPosition;
	}
	
	
}

