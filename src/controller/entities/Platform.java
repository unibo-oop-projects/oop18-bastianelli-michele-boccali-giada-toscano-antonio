package controller.entities;

import common.events.CollisionEvent;
import common.events.UpdateEvent;
import controller.GameController;
import enumerators.PlatformType;
import model.factories.AbstractFactory;
import view.EntityViewImpl;
import view.GameView;

public class Platform extends AbstractEntity {
	
	public Platform(PlatformType platformType) {
		model = AbstractFactory.createPlatform(platformType, GameController.getInstance().getGameModel().getPlatformSet(), GameView.getInstance().getScreenDimension(), GameController.getInstance().getStep());
		view = new EntityViewImpl(model);
		view.fitViewToDimension(false);
	}
	
	@Override
	void handleUpdateEvent(UpdateEvent updateEvent) {
		// TODO Auto-generated method stub
		
	}

	@Override
	void handleCollisionEvent(CollisionEvent collisionEvent) {
		// TODO Auto-generated method stub

	}
}
