package model.components;

import controller.entities.Entity;

public abstract class AbstractCollisionEffect extends AbstractComponent implements Collision {

	@Override
	public abstract void applyCollisionEffect(Entity entity);

}
