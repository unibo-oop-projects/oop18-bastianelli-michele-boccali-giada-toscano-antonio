package model.components;

import model.physics.Speed;

public abstract class AbstractMovement extends AbstractComponent implements Movement {

	private Speed speed;
	
	public AbstractMovement(Speed speed) {
		this.speed = speed;
	}

	protected Speed getSpeed() {
		return speed;
	}

	protected void setSpeed(Speed speed) {
		this.speed = speed;
	}
	

}
