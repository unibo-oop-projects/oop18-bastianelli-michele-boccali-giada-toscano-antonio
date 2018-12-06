package controller.entities;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.Body;

import com.google.common.eventbus.Subscribe;

import common.EventBusConnection;
import common.events.CollisionEvent;
import enumerators.EntityType;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import model.physics.Box2DUtils;
import view.entities.EntityView;

/**
 * This Entity can handle multiple type of events.
 * Call the super() constructor to register on the bus.
 */
public abstract class AbstractEntity extends EventBusConnection implements Entity {

	private EntityModel model;
	private EntityView view;
	
	public AbstractEntity(final EntityModel model, final EntityView view) {
		super();
		this.model = model;
		this.view = view;
	}
	
	/**
	 * @param collisionEvent is received when a collision occurs.
	 */
	@Subscribe
	protected abstract void handleCollisionEvent(CollisionEvent collisionEvent);
	
	/**
	 * @return the entity model
	 */
	protected final EntityModel getModel() {
		return model;
	}
	
	/**
	 * @return the entity view
	 */
	protected final EntityView getView() {
		return view;
	}
	@Override
	public final EntityType getEntityType() {
		return model.getEntityType();
	}
	@Override
	public final Point2D getPhysicPosition() {
		return model.getPhysicPosition();
	}
	@Override
	public final Point2D getViewPosition() {
		return view.getViewPosition();
	}

	public final Dimension2D getDimension() {
		return model.getDimension();
	}
	
	@Override
	public final Body getBody() {
		return model.getPhysicEntity().getBody();
	}

	@Override
	public final float getTopSide() {
		return (float) model.getPhysicPosition().getY();
	}

	@Override
	public final float getLeftSide() {
		return (float) model.getPhysicPosition().getX();
	}

	@Override
	public final float getBottomSide() {
		return (float) (model.getPhysicPosition().getY() + model.getDimension().getHeight());
	}

	@Override
	public final float getRightSide() {
		return (float) (model.getPhysicPosition().getX() + model.getDimension().getWidth());
	}

	@Override
	public final Vec2 getCenter() {
		final float halfH = (float) model.getDimension().getHeight() / 2;
		final float halfW = (float) model.getDimension().getWidth() / 2;
		return Box2DUtils.pointToVec(getPhysicPosition().add(halfW, halfH));
	}
	
	
}
