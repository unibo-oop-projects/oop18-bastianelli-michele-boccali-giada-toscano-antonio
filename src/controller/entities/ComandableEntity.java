package controller.entities;

import java.util.EventListener;

import common.events.MovementEvent;

/**
 *	Represents an entity (such as a Player) that can receive an {@link MovementEvent} from the user
 */
public interface ComandableEntity extends EventListener {
	
	/**
	 * @param UserInputEvent must contain the direction to which the entity has to move to
	 */
	void handleInputEvent(final MovementEvent event);
}
