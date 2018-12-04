package model.components;

import controller.entities.Entity;
import model.entities.EntityModel;

public abstract class AbstractCollisionEffect extends AbstractComponent implements Collision {

	public AbstractCollisionEffect(EntityModel owner) {
		super(owner);
	}

	@Override
	public abstract void applyCollisionEffect(Entity entity);

}
