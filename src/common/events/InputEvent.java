package common.events;

import enumerators.MovementDirection;

/**
 *	InputEvent contain the movement direction from {@link MovementDirection} that has to be communicated
 */
public class InputEvent implements Event {
	
	private MovementDirection movementDirection;
	
	public InputEvent(MovementDirection movementDirection) {
		this.movementDirection = movementDirection;
	}
	
	public MovementDirection getDirection() {
		return movementDirection;
	}
}
