package model.components;

import javafx.geometry.Point2D;
import model.entities.EntityModel;

public class Jump extends AbstractComponent {

	private float jumpHeight;
	private static final double X_VALUE = 0;

	public Jump(final EntityModel owner, final float jumpHeight) {
		super(owner);
		this.jumpHeight = jumpHeight;
	}

	public final void jump() {
		this.getOwner().getPhysicEntity().setLinearVelocity(new Point2D(X_VALUE, -jumpHeight));
	}
	
	public final void jumpFromExternalForce(float externalForce) {
		this.getOwner().getPhysicEntity().setLinearVelocity(new Point2D(X_VALUE, externalForce));
	}
	
	public final void jumpMax(float externalForce) {
		final float maxJump = Math.max(externalForce, jumpHeight);
		this.getOwner().getPhysicEntity().setLinearVelocity(new Point2D(X_VALUE, -maxJump));
	}
}
