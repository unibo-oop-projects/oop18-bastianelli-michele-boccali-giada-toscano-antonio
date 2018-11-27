package controller.entities;

import common.events.CollisionEvent;
import common.events.UpdateEvent;
import controller.GameController;
import enumerators.PlatformType;
import model.factories.AbstractFactory;
import view.EntityViewImpl;

public class Platform extends AbstractEntity {
	
	public Platform(PlatformType platformType) {
		model = AbstractFactory.createPlatform(platformType, GameController.getInstance().getGameModel().getPlatformSet(), GameController.getInstance().getStep());
		view = new EntityViewImpl(model);
		view.fitViewToDimension(false);
	}
	
	@Override
	void handleUpdateEvent(UpdateEvent updateEvent) {
		
	}

	@Override
	void handleCollisionEvent(CollisionEvent collisionEvent) {
		// TODO Auto-generated method stub

	}
	
}
