package controller.entities;

import com.google.common.eventbus.Subscribe;

import common.EventBusConnection;
import common.events.CollisionEvent;
import common.events.UpdateEvent;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import view.EntityView;

/**
 * This Entity can handle {@link UpdateEvent} and {@link CollisionEvent}.
 * This entity is registered on the {@link UpdateEvent}.
 */
public abstract class AbstractEntity extends EventBusConnection implements Entity {
	
	protected EntityModel model;
	protected EntityView view;
	
	public AbstractEntity() {
		super();
	}
	
	/**
	 * @param updateEvent is received when an update occurs
	 */
	@Subscribe
	abstract void handleUpdateEvent(UpdateEvent updateEvent);
	
	/**
	 * @param collisionEvent is received when a collision occurs.
	 */
	@Subscribe
	abstract void handleCollisionEvent(CollisionEvent collisionEvent);
	
	public Point2D getPhysicPosition() {
		return model.getPhysicPosition();
	}
	
	public Point2D getViewPosition() {
		return view.getViewPosition();
	}
	
	public Dimension2D getDimension() {
		return model.getDimension();
	}
}
