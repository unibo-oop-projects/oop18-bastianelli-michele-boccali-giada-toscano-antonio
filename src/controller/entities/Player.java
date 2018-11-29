package controller.entities;

import common.events.CollisionEvent;
import common.events.InputEvent;
import enumerators.MovementDirection;
import model.components.ComandableMovement;
import model.entities.EntityModel;
import view.entities.EntityView;

public class Player extends AbstractComandableEntity {
	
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

	@Override
	void handleInputEvent(InputEvent event) {
		this.getModel().getComponent(ComandableMovement.class).move(MovementDirection.LEFT);
	}

}
