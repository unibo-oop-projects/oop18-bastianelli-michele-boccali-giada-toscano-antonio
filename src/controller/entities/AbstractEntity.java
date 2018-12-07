package controller.entities;

import org.jbox2d.dynamics.Body;

import com.google.common.eventbus.Subscribe;

import common.EventBusConnection;
import common.events.CollisionEvent;
import enumerators.EntityType;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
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
	
	@Override
	public final EntityModel getModel() {
		return model;
	}
	
	@Override
	public final EntityView getView() {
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
	

	public void destroy() {
		
	}
}
