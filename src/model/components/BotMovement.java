package model.components;

import enumerators.MovementDirection;
import model.physics.Speed;

public class BotMovement extends AbstractMovement implements UpdableComponent {

	public BotMovement(Speed speed) {
		super(speed);
	}
	
	public void update() {
		autoMove();
	}
	
	private void autoMove() {
	}

	@Override
	public void move(MovementDirection direction) {
		//calculate direction
		//move
	}


}
