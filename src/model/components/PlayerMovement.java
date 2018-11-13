package model.components;

import enumerators.MovementDirection;
import model.physics.Speed;

public class PlayerMovement extends AbstractMovement {

	public PlayerMovement(Speed speed) {
		super(speed);
	}
	
	@Override
	public void update() {
		//
	}
	
	public void move(MovementDirection direction) {
		//calculate movement and direction
		//this.getOwner().getPhysicEntity().applyImpulse(speed.speedToPoint());
	}
}
