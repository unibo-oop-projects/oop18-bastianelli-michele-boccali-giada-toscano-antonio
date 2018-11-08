package model.physics;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.Body;
import org.jbox2d.dynamics.World;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

public class PhysicEntityImpl implements PhysicEntity {

	private Body body;
	private Dimension2D dimension;
	
	
	public PhysicEntityImpl(Body body, Dimension2D dimension) {
		this.body = body;
		this.dimension = dimension;
	}
	
	@Override
	public Body getBody() {
		return this.body; 
	}

	@Override
	public Point2D getPosition() {
		return Box2DUtils.vecToPoint(body.getPosition());
	}


	@Override
	public Dimension2D getDimension() {
		return dimension;
	}

	@Override
	public void setLinearVelocity(Point2D velocity) {
		body.setLinearVelocity(Box2DUtils.pointToVec(velocity));
	}

	@Override
	public Point2D getLinearVelocity() {
		return Box2DUtils.vecToPoint(body.getLinearVelocity());
	}

	@Override
	public void applyImpulse(Point2D impulse) {
		body.applyLinearImpulse(Box2DUtils.pointToVec(impulse).mul(body.getMass()), body.getWorldCenter(), true);
	}
	
	@Override
	public void applyForce(Vec2 force, Vec2 point) {
		body.applyForce(force, point);
	}

	@Override
	public void setGravityScale(double scale) {
		body.setGravityScale((float) scale);
	}

	@Override
	public boolean isSolid() {
		return body.getFixtureList().isSensor();
	}

	@Override
	public void setToSleep(boolean allowSleep) {
		body.setSleepingAllowed(allowSleep);
	}

	@Override
	public boolean isSleeping() {
		return body.isSleepingAllowed();
	}

	@Override
	public void removeBodyFromWorld(World world) {
		world.destroyBody(body);
	}
}
