package view;

import controller.GameController;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;

public class Camera {
	
	private Rectangle2D screenSize;
	private Point2D cameraPosition;
	
	public Point2D getCameraPosition() {
		return cameraPosition;
	}

	public Camera() {
		//screenSize = MainView.getScreenSize();
	}
	
	public double metersToPixels(double meters) {
		//TODO: implementation
		return 0.0;
	}
	
	public double pixelsToMeters(double pixels) {
		//TODO: implementation
		return 0.0;
	}
	
	public Point2D physicsPointToCamera() {
		//TODO: implementation
		return null;
	}
	
	public Point2D cameraPointToPhysics() {
		//TODO: implementation
		return null;
	}
	
	public void update() {
		//TODO: implementation
	}
	
	private Point2D getPlayerPosition() {
		GameController.getInstance();
		return GameController.getPlayer().getPosition();
	}
	
	
}

