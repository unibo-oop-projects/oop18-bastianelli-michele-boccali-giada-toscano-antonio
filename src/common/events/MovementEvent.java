package common.events;

import javafx.geometry.Point2D;

public class MovementEvent implements Event {
	
	private final Point2D movementValue;

	public MovementEvent(final Point2D movementValue) {
		this.movementValue = movementValue;
	}

	/**
	 * Get the movement value requested
	 * @return
	 * 		the movement value represented as a Point2D
	 */
	public final Point2D getMovementValue() {
		return movementValue;
	}

}
