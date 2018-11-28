package controller.entities;

/**
 * The controller for a platform where the player jumps on
 */

import common.events.CollisionEvent;
import controller.GameController;
import enumerators.PlatformType;
import model.factories.AbstractFactory;
import view.entities.EntityViewImpl;

public class Platform extends AbstractEntity {
	
	/**
	 * Creates a new platform and adds it to the view
	 * @param the platformType
	 */
	public Platform(PlatformType platformType) {
		model = AbstractFactory.createPlatform(platformType, GameController.getInstance().getGameModel().getPlatformSet(), GameController.getInstance().getStep());
		view = new EntityViewImpl(model);
		view.fitViewToDimension(false);
	}
	
	@Override
	public void updateEntity() {
		
	}

	@Override
	protected void handleCollisionEvent(CollisionEvent collisionEvent) {
		// TODO Auto-generated method stub
	}
	
}
