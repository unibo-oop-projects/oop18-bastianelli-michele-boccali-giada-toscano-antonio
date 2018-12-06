package controller.entities;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.Body;
import org.jbox2d.dynamics.World;

import enumerators.EntityType;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import view.entities.EntityView;

/**
 * Base interface implemented by the entity's controllers.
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

	/**
	 * Get the entity type.
	 * @return the entity type,
	 */
	EntityType getEntityType();

	/**
	 * @return the physic body of the entity
	 */
	Body getBody();

	/**
	 * @return the top side position of the entity
	 */
	float getTopSide();
	
	/**
	 * @return the left side position of the entity
	 */
	float getLeftSide();
	
	/**
	 * @return the bottom side position of the entity
	 */
	float getBottomSide();
	
	/**
	 * @return the right side position of the entity
	 */
	float getRightSide();
	
	/**
	 * @return the center of the entity box
	 */
	Vec2 getCenter();
	
	/**
	 * Update the entity when a tick occurs.
	 */
	void updateEntity();
	
	/**
	 * @return the entity model
	 */
	EntityModel getModel();
	
	/**
	 * @return the entity view
	 */
	EntityView getView();
	
}
