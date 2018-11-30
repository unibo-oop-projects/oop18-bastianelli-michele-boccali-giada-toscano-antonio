package controller.entities;

import common.events.InputEvent;
import common.events.InputListener;

/**
 *	Represents an entity (such as a Player) that can receive an {@link InputEvent} from the real world.
 */
public abstract class AbstractComandableEntity extends AbstractEntity implements InputListener {

	
	/**
	 * @param InputEvent must contain the direction to which the entity has to move to
	 */
	abstract void handleInputEvent(InputEvent inputEvent);
}
