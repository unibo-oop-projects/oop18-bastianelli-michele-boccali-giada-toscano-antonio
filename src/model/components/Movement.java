package model.components;

import javafx.geometry.Point2D;

/**
 * Interface to represents a movement component
 */
public interface Movement {

	/** Move the entity to the desired direction
	 * @param direction
	 * 			the direction of the movement to be applied.
	 */
	void move(Point2D movementValue);
}
