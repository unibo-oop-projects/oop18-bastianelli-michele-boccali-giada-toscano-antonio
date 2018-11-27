package controller.entities;

import common.events.CollisionEvent;
import common.events.UpdateEvent;
import controller.GameController;
import enumerators.PlatformType;
import model.entities.PlatformModel;
import model.factories.AbstractFactory;
import view.EntityView;
import view.EntityViewImpl;
import view.GameView;

public class Platform extends AbstractEntity {
	
	private PlatformModel platformModel;
	private EntityView entityView;
	
	public Platform(PlatformType platformType) {
		
		platformModel = AbstractFactory.createPlatform(platformType, GameController.getInstance().getLevelEntities().getPlatformSet(), GameView.getInstance().getScreenDimension(), GameController.getInstance().getStep());
		entityView = new EntityViewImpl(platformModel);
		entityView.fitViewToDimension(true);
	}
	
	@Override
	void handleUpdateEvent(UpdateEvent updateEvent) {
		// TODO Auto-generated method stub
		
	}

	@Override
	void handleCollisionEvent(CollisionEvent collisionEvent) {
		// TODO Auto-generated method stub

	}
	
	public PlatformModel getModel() {
		return platformModel;
	}
	
	public EntityView getView() {
		return entityView;
	}
}
