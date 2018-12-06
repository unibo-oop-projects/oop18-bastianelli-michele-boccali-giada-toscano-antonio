package model.physics;

import java.util.Optional;

import org.jbox2d.collision.shapes.PolygonShape;
import org.jbox2d.dynamics.Body;
import org.jbox2d.dynamics.BodyDef;
import org.jbox2d.dynamics.BodyType;
import org.jbox2d.dynamics.FixtureDef;
import org.jbox2d.dynamics.World;

import controller.GameController;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

public final class BodyBuilderImpl implements BodyBuilder {

	private Optional<Point2D> pos;
	private Optional<Dimension2D> dimension;
	private float frictionValue = 0;
	private float densityValue = 1;
	private float restitutionValue = 0;
	private float gravityValue = 1;
	private boolean isSubjectToForces = true;
    private boolean isSolid = true;
    private boolean isMoveable = true;
    private boolean isAllowedToSleep = false;
    private World world;

    private static final BodyBuilder BUILDER = new BodyBuilderImpl(GameController.getInstance().getGameModel().getWorld());

    private BodyBuilderImpl(final World world) {
		this.world = world;
	}

    /**
     * Get the BodyBuider unique instance.
     * @return
     * 		the body builder
     */
    public static BodyBuilder getInstance() {
    	return BUILDER;
    }

	@Override
	public BodyBuilder position(final Point2D position) {
		this.pos = Optional.of(position);
        return this;
	}

	@Override
	public BodyBuilder size(final Dimension2D size) {
		 this.dimension = Optional.of(size);
	     return this;
	}

	@Override
	public BodyBuilder subjectToForces(final boolean isSubjectToForces) {
		this.isSubjectToForces = isSubjectToForces;
        return this;
	}

	@Override
	public BodyBuilder solid(final boolean isSolid) {
		this.isSolid = isSolid;
        return this;
	}

	@Override
	public BodyBuilder moveable(final boolean moveable) {
		this.isMoveable = moveable;
		return this;
	}

	@Override
	public BodyBuilder friction(final float friction) {
		this.frictionValue = friction;
		return this;
	}

	@Override
	public BodyBuilder restitution(final float restitution) {
		this.restitutionValue = restitution;
		return this;
	}
	
	@Override
	public BodyBuilder density(final float density) {
		this.densityValue = density;
		return this;
	}
		
	@Override
	public BodyBuilder gravity(final float gravity) {
		this.gravityValue = gravity;
		return this;
	}

	@Override
	public BodyBuilder allowedToSleep(final boolean allowedToSleep) {
		this.isAllowedToSleep = allowedToSleep;
		return this;
	}

	@Override
	public PhysicEntity build() {
		checkDataValidity();
		
		final BodyDef bodyDef = new BodyDef();
		bodyDef.setFixedRotation(true);
		bodyDef.setLinearDamping(0);
        bodyDef.setType(makeType());
        bodyDef.setPosition(Box2DUtils.pointToVec(pos.get()));
        
        final Body body = world.createBody(bodyDef);
        body.setSleepingAllowed(isAllowedToSleep);
        final FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.setFriction(frictionValue);
        fixtureDef.setSensor(!isSolid);
        fixtureDef.setDensity(densityValue);
        fixtureDef.setRestitution(restitutionValue);
        final PolygonShape shape = new PolygonShape();
        shape.setAsBox((float) dimension.get().getWidth() / 2, (float) dimension.get().getHeight() / 2);
        fixtureDef.setShape(shape);
        
        body.createFixture(fixtureDef);
        //body.resetMassData();
        body.setGravityScale(gravityValue);
        
        return new PhysicEntityImpl(body, dimension.get());
	}
	
	private BodyType makeType() {
        if (!isMoveable) {
            return BodyType.STATIC;
        }
        if (!isSubjectToForces) {
            return BodyType.KINEMATIC;
        }
        return BodyType.DYNAMIC;
    }
	
	private void checkDataValidity() {
		assertPresent(pos, "Position");
        assertPresent(dimension, "Size");
    }
	
	private void assertPresent(final Optional<?> opt, final String varName) {
        if (!opt.isPresent()) {
            throw new IllegalArgumentException(varName + "not specified");
        }
    }
}
