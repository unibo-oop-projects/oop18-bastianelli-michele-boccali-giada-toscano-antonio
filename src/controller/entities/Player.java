package controller.entities;

import common.events.CollisionEvent;
import javafx.geometry.Point2D;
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

	@Override
	public void handleInputEvent(final Point2D point) {
		this.getModel().getComponent(ComandableMovement.class).move(point);
	}

}