package model.components;

import controller.CollisionHandler.CollisionSide;
import controller.entities.Entity;

/**
 * Component to be used when a collision on the owner occurs.
 */
public interface Collision extends Component {

	/**
	 * Apply the collision effect on the collided body.
	 * @param collidedEntity
	 * 			the entity who collided
	 * @param side
	 * 			the collision side
	 */
	void applyCollisionEffect(Entity collidedEntity, CollisionSide side);
}
