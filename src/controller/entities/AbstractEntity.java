package controller.entities;

import com.google.common.eventbus.Subscribe;

import common.EventBusConnection;
import common.events.CollisionEvent;
import common.events.UpdateEvent;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import view.entities.EntityView;

/**
 * This Entity can handle {@link UpdateEvent} and {@link CollisionEvent}.
 * This entity is registered on the {@link UpdateEvent}.
 * Call the super() constructor to register on the bus.
 */
public abstract class AbstractEntity extends EventBusConnection implements Entity {
	
	private EntityModel model;
	private EntityView view;
	
	public AbstractEntity(EntityModel model, EntityView view) {
		super();
		this.model = model;
		this.view = view;
	}
	
	/**
	 * @param collisionEvent is received when a collision occurs.
	 */
	@Subscribe
	protected abstract void handleCollisionEvent(CollisionEvent collisionEvent);
	
	protected EntityModel getModel() {
		return model;
	}

	protected EntityView getView() {
		return view;
	}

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
