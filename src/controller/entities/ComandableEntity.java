package controller.entities;

import java.util.EventListener;

import common.events.InputEvent;

/**
 *	Represents an entity (such as a Player) that can receive an {@link InputEvent} from the user
 */
public interface ComandableEntity extends EventListener {
	
	/**
	 * @param InputEvent must contain the direction to which the entity has to move to
	 */
	abstract void handleInputEvent(InputEvent inputEvent);
}
