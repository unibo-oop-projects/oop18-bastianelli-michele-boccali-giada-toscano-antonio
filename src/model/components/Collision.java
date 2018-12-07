package model.components;

import controller.entities.Entity;

/**
 * Component to be used when a collision on the owner occurs.
 */
public interface Collision extends Component {

	/**
	 * Apply the collision effect on the collided body.
	 * @param entity
	 */
	void applyCollisionEffect(Entity entity);
}
