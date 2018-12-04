package controller.entities;

import java.util.EventListener;

import common.events.UserInputEvent;
import javafx.geometry.Point2D;

/**
 *	Represents an entity (such as a Player) that can receive an {@link UserInputEvent} from the user
 */
public interface ComandableEntity extends EventListener {
	
	/**
	 * @param UserInputEvent must contain the direction to which the entity has to move to
	 */
	abstract void handleInputEvent(Point2D point);
}
