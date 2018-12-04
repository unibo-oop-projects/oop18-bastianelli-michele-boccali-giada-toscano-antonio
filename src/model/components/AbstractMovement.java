package model.components;

import model.entities.EntityModel;

public abstract class AbstractMovement extends AbstractComponent implements Movement {

	private float speed;
	
	public AbstractMovement(EntityModel owner, float speed) {
		super(owner);
		this.speed = speed;
	}

	protected float getSpeed() {
		return speed;
	}

	protected void setSpeed(float speed) {
		this.speed = speed;
	}
	

}
