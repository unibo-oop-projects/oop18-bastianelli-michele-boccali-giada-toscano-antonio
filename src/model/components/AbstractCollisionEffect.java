package model.components;

import controller.entities.AbstractComandableEntity;

public abstract class AbstractCollisionEffect extends AbstractComponent implements Collision {

	@Override
	public abstract void applyCollisionEffect(AbstractComandableEntity entity);

}
