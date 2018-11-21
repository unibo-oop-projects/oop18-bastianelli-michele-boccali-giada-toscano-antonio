package model.components;

import enumerators.MovementDirection;
import model.physics.Speed;

public class ComandableMovement extends AbstractMovement {

	public ComandableMovement(Speed speed) {
		super(speed);
	}
	
	public void move(MovementDirection direction) {
		//calculate movement and direction
		//this.getOwner().getPhysicEntity().applyImpulse(speed.speedToPoint());
	}
}
