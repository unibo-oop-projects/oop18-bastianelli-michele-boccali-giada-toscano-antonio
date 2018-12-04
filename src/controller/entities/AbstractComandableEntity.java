package controller.entities;

import common.events.UserInputEvent;

/**
 *	Represents an entity (such as a Player) that can receive an {@link UserInputEvent} from the real world.
 */
@Deprecated
public abstract class AbstractComandableEntity extends AbstractEntity {

	
	/**
	 * @param UserInputEvent must contain the direction to which the entity has to move to
	 */
	abstract void handleInputEvent(UserInputEvent inputEvent);
}
