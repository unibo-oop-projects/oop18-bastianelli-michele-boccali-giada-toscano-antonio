package controller;

import com.google.common.eventbus.EventBus;
import com.google.common.eventbus.Subscribe;

import common.CollisionEvent;
import common.UpdateEvent;
import javafx.geometry.Point2D;
import model.EntityModel;
import model.GameModel;
import view.EntityViewImpl;

/**
 * This Entity can handle {@link UpdateEvent} and {@link CollisionEvent}
 */
public abstract class AbstractEntity implements Entity {
	
	protected EventBus eventBus;
	protected EntityModel model;
	protected EntityViewImpl view;
	
	public AbstractEntity() {
		eventBus = GameModel.getEventBus();
	}
	
	
	/**
	 * @param updateEvent is received when the physic world gets updated.
	 */
	@Subscribe
	abstract void handleUpdateEvent(UpdateEvent updateEvent);
	
	/**
	 * @param collisionEvent is received when a collision occurs.
	 */
	@Subscribe
	abstract void handleCollisionEvent(CollisionEvent collisionEvent);
	
	public Point2D getPhysicPosition() {
		return model.getPosition();
	}
	
	public Point2D getViewPosition() {
		return view.getViewPosition();
	}
}
