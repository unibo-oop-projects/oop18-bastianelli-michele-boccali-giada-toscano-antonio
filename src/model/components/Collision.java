package model.components;

import controller.entities.AbstractComandableEntity;

public interface Collision extends Component {

	/**
	 * Apply the collision effect on the collided body
	 * @param entity
	 */
	public void applyCollisionEffect(AbstractComandableEntity entity);
}
