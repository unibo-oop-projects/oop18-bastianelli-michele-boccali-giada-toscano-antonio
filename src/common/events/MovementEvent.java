package common.events;

import org.jbox2d.common.Vec2;

public class MovementEvent implements Event {
	
	private final Vec2 movementValue;

	public MovementEvent(final Vec2 movementValue) {
		this.movementValue = movementValue;
	}

	/**
	 * Get the movement value requested
	 * @return
	 * 		the movement value represented as a Point2D
	 */
	public final Vec2 getMovementValue() {
		return movementValue;
	}

}
