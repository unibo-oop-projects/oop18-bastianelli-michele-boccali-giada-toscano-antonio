package model.components;

import javafx.geometry.Point2D;
import model.entities.EntityModel;

public class ComandableMovement extends AbstractMovement {

	public ComandableMovement(EntityModel owner, float speed) {
		super(owner, speed);
	}
	
	public void move(Point2D point) {
		final Point2D movement = point.multiply(this.getSpeed());
		this.getOwner().getPhysicEntity().applyImpulse(movement);
	}
}
