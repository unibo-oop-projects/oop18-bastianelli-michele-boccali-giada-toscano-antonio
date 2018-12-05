package controller.entities;

import org.jbox2d.dynamics.Body;
import org.jbox2d.dynamics.World;

import enumerators.EntityType;
import javafx.geometry.Point2D;
import view.entities.EntityView;

/**
 * Base interface implemented by the entity's controllers
 */
public interface Entity {

	/**
	 * @return the physic position of the entity got by the {@link World}.
	 */
	Point2D getPhysicPosition();
	
	/**
	 * @return the node position of the entity got by his view {@link EntityView}.
	 * The node position depends on the camera position and the physic position.
	 */
	Point2D getViewPosition();

	EntityType getEntityType();

	Body getBody();

	float getTopSide();
	
	float getLeftSide();
	
	float getBottomSide();
	
	float getRightSide();
	
	Point2D getCenter();
	
	/**
	 * Update the entity when a tick occurs.
	 */
	void updateEntity(); 
	
}
