package controller.entities;

import com.google.common.eventbus.Subscribe;

import common.events.InputEvent;


	/**
	 *	Represents an entity (such as a Player) that can receive an {@link InputEvent} from the real world.
	 */
	public abstract class AbstractComandableEntity extends AbstractEntity {

	
	/**
	 * @param InputEvent must contain the direction to which the entity has to move to
	 */
	@Subscribe
	abstract void handleInputEvent(InputEvent inputvent);
}
