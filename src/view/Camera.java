package view;

import controller.GameController;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

public class Camera {
	
	private Dimension2D screenSize;
	private Point2D cameraPosition;
	
	public Camera() {
		screenSize = GameView.getScreenDimension();
		cameraPosition = new Point2D(0, screenSize.getHeight());
	}
		
	
	public double metersToPixels(double meters) {
		//TODO: implementation
		return 0.0;
	}
	
	public double pixelsToMeters(double pixels) {
		//TODO: implementation
		return 0.0;
	}
	
	public Point2D physicsPointToCamera(Point2D physicPoint) {
		//TODO: implementation
		return null;
	}
	
	public Point2D cameraPointToPhysics(Point2D physicPoint) {
		//TODO: implementation
		return null;
	}
	
	public void update() {
		//TODO: implementation
	}
	
	private Point2D getPlayerPosition() {
		return GameController.getPlayer().getPhysicPosition();
	}
	
	public Point2D getCameraPosition() {
		return cameraPosition;
	}
	
	
}

