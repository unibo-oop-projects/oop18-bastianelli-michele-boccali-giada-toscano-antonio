package common.events;

import enumerators.MovementDirection;

/**
 *	InputEvent contain the movement direction from {@link MovementDirection} that has to be communicated
 */
public class UserInputEvent implements Event {
	
	private MovementDirection movementDirection;
	private int counter;
	
	public UserInputEvent(int counter, MovementDirection movementDirection) {
		this.counter = counter;
		this.movementDirection = movementDirection;
	}
	
	public MovementDirection getDirection() {
		return movementDirection;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}
}
