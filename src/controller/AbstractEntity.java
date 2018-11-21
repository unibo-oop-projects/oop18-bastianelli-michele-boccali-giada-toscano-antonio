package controller;

import com.google.common.eventbus.Subscribe;

import common.CollisionEvent;
import common.UpdateEvent;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.EntityModel;
import model.GameModel;
import view.EntityView;

/**
 * This Entity can handle {@link UpdateEvent} and {@link CollisionEvent}.
 * This entity is registered on the {@link UpdateEvent}.
 */
public abstract class AbstractEntity implements Entity {
	
	protected EntityModel model;
	protected EntityView view;
	
	public AbstractEntity() {
		GameModel.getEventBus().register(this);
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
