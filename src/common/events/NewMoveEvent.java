package common.events;

import javafx.geometry.Point2D;

public class NewMoveEvent implements Event {
	
	private Point2D movementValue;

	public NewMoveEvent(Point2D movementValue) {
		this.movementValue = movementValue;
	}

	public Point2D getMovementValue() {
		return movementValue;
	}

}
