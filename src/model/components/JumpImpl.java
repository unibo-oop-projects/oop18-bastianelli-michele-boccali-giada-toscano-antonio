package model.components;

import javafx.geometry.Point2D;
import model.entities.EntityModel;

public class JumpImpl extends AbstractComponent implements Jump {

	private float jumpHeight;
	private static final double X_VALUE = 0;

	public JumpImpl(final EntityModel owner, final float jumpHeight) {
		super(owner);
		this.jumpHeight = jumpHeight;
	}
	
	@Override
	public final void jump() {
		this.getOwner().getPhysicEntity().setLinearVelocity(new Point2D(X_VALUE, -jumpHeight));
	}
	
	@Override
	public final void jumpFromExternalForce(final float externalForce) {
		this.getOwner().getPhysicEntity().setLinearVelocity(new Point2D(X_VALUE, externalForce));
	}
	
	@Override
	public final void jumpMax(final float externalForce) {
		final float maxJump = Math.max(externalForce, jumpHeight);
		this.getOwner().getPhysicEntity().setLinearVelocity(new Point2D(X_VALUE, -maxJump));
	}
}
