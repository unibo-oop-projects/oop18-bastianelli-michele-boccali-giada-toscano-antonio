package controller.entities;

/**
 * The controller for a platform where the player jumps on
 */

import common.events.CollisionEvent;
import controller.GameController;
import model.entities.EntityModel;
import view.entities.EntityView;

public class Platform extends AbstractEntity {
	
	/**
	 * Creates a new platform and adds it to the view
	 * @param the platformType
	 */
	public Platform(EntityModel model, EntityView view) {
		super(model, view);
	}

	@Override
	protected void handleCollisionEvent(CollisionEvent collisionEvent) {
		// TODO Auto-generated method stub
	}

	@Override
	public void updateEntity() {
		getView().updateView();
		
	}
	
}
