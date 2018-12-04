package controller.entities;

import com.google.common.eventbus.Subscribe;

import common.Log;
import common.events.CollisionEvent;
import common.events.MovementEvent;
import model.components.ComandableMovement;
import model.entities.EntityModel;
import view.entities.EntityView;

public class Player extends AbstractEntity implements ComandableEntity {
	
	public Player(EntityModel model, EntityView view) {
		super(model, view);
	}

	@Override
	public
	void updateEntity() {
		this.getView().updateView();
	}

	@Override
	protected void handleCollisionEvent(CollisionEvent event) {
		
	}

	@Subscribe
	public void handleInputEvent(final MovementEvent event) {
		Log.add("player risvegliato");
		this.getModel().getComponent(ComandableMovement.class).move(event.getMovementValue());
	}

}