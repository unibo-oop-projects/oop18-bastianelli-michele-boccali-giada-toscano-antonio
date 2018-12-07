package model.components;

import org.jbox2d.common.Vec2;

import model.entities.EntityModel;
import model.physics.Box2DUtils;

/**
 *	Move when requested.
 */
public class ComandableMovement extends AbstractMovement {

	public ComandableMovement(EntityModel owner, float speed) {
		super(owner, speed);
	}
	
	public void move(Vec2 point) {
		final Vec2 moVec2 = point.mul(this.getSpeed());
		this.getOwner().getPhysicEntity().applyImpulse(Box2DUtils.vecToPoint(moVec2));
	}
}
