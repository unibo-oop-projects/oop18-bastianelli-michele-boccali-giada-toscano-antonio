package model.components;

import javafx.geometry.Point2D;
import model.entities.EntityModel;
import model.physics.Box2DUtils;

public class AutoMovement extends AbstractComponent implements UpdableComponent {
	
	private Point2D speed;
	private double surfaceWidth;

	public AutoMovement(final EntityModel owner, final Point2D speed, final double surfaceWidth) {
		super(owner);
		this.speed = speed;
		this.surfaceWidth = surfaceWidth;
	}

	@Override
	public void update() {
		this.getOwner().getPhysicEntity().applyForce(Box2DUtils.pointToVec(speed), Box2DUtils.pointToVec(new Point2D(1, 0)));
	}

}
