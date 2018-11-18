package model.physics;

import java.util.Optional;

import org.jbox2d.collision.shapes.PolygonShape;
import org.jbox2d.dynamics.Body;
import org.jbox2d.dynamics.BodyDef;
import org.jbox2d.dynamics.BodyType;
import org.jbox2d.dynamics.FixtureDef;
import org.jbox2d.dynamics.World;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.GameModel;

public class BodyBuilderImpl implements BodyBuilder {

	private Optional<Point2D> pos;
	private Optional<Dimension2D> dimension;
	private float friction = 0;
	private float density;
	private float restitution = 0;
	private float gravity = 1;
	private boolean isSubjectToForces = true;
    private boolean isSolid = true;
    private boolean isMoveable = true;
    private boolean isAllowedToSleep = true;
    private World world;
    
    
    // test
    private final static BodyBuilder BUILDER = new BodyBuilderImpl(GameModel.getInstance().getWorld());
    //private final static BodyBuilder BUILDER = new BodyBuilderImpl(GameModel.getWorld());
    
    private BodyBuilderImpl(World world) {
		this.world = world;
	}
    
    public static BodyBuilder getInstance() {
    	return BUILDER;
    }
    
	@Override
	public BodyBuilder position(Point2D position) {
		this.pos = Optional.of(position);
        return this;
	}

	@Override
	public BodyBuilder size(Dimension2D size) {
		 this.dimension = Optional.of(size);
	     return this;
	}

	@Override
	public BodyBuilder subjectToForces(boolean isSubjectToForces) {
		this.isSubjectToForces = isSubjectToForces;
        return this;
	}

	@Override
	public BodyBuilder solid(boolean isSolid) {
		this.isSolid = isSolid;
        return this;
	}

	@Override
	public BodyBuilder moveable(boolean moveable) {
		this.isMoveable = moveable;
		return this;
	}

	@Override
	public BodyBuilder friction(double friction) {
		this.friction = (float) friction;
		return this;
	}

	@Override
	public BodyBuilder restitution(double restitution) {
		this.restitution = (float) restitution;
		return this;
	}
	
	@Override
	public BodyBuilder density(double density) {
		this.density = (float) density;
		return this;
	}
		
	@Override
	public BodyBuilder gravity(float gravity) {
		this.gravity = gravity;
		return this;
	}

	@Override
	public BodyBuilder allowedToSleep(boolean allowedToSleep) {
		this.isAllowedToSleep = allowedToSleep;
		return this;
	}

	@Override
	public PhysicEntity build() {
		checkDataValidity();
		
		final BodyDef bodyDef = new BodyDef();
		bodyDef.setFixedRotation(true);
        bodyDef.setType(makeType());
        bodyDef.setPosition(Box2DUtils.pointToVec(pos.get()));
        
        Body body = world.createBody(bodyDef);
        body.setSleepingAllowed(isAllowedToSleep);
        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.setFriction(friction);
        fixtureDef.setSensor(!isSolid);
        fixtureDef.setDensity(density);
        fixtureDef.setRestitution(restitution);
        final PolygonShape shape = new PolygonShape();
        shape.setAsBox((float) dimension.get().getWidth() / 2, (float) dimension.get().getHeight() / 2);
        fixtureDef.setShape(shape);
        body.createFixture(fixtureDef);
        body.resetMassData();
        body.setGravityScale(gravity);
        
        PhysicEntity entity = new PhysicEntityImpl(body, dimension.get());

        return entity;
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
//		if(makeType() == BodyType.DYNAMIC && density == 0) {
//			throw new IllegalArgumentException("Cant' use zero density with dynamic body!");
//		}
		assertPresent(pos, "Position");
        assertPresent(dimension, "Size");
    }
	
	private void assertPresent(final Optional<?> opt, final String varName) {
        if (!opt.isPresent()) {
            throw new IllegalArgumentException(varName + "not specified");
        }
    }
}
