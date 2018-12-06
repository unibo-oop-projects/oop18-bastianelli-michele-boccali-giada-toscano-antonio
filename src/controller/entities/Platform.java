package controller.entities;

/**
 * The controller for a platform where the player jumps on
 */

import common.events.CollisionEvent;
import model.entities.EntityModel;
import view.entities.EntityView;

public class Platform extends AbstractEntity {

	/**
	 * Creates a new platform and adds it to the view.
	 * @param the platformType
	 */
	public Platform(final EntityModel model, final EntityView view) {
		super(model, view);
	}

	@Override
	protected void handleCollisionEvent(final CollisionEvent collisionEvent) {
		// TODO Auto-generated method stub
	}

	@Override
	public void updateEntity() {
		getView().updateView();
		
	}
	
}
