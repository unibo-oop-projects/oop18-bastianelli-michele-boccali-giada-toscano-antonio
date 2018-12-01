package controller.entities;

import common.events.CollisionEvent;
import model.entities.EntityModel;
import view.entities.EntityView;

public class Enemy extends AbstractEntity {
	
	public Enemy(EntityModel model, EntityView view) {
		super(model, view);
	}

	@Override
	public void updateEntity() {
		this.getView().updateView();
	}

	@Override
	protected void handleCollisionEvent(CollisionEvent collisionEvent) {
		// TODO Auto-generated method stub
		
	}
}
