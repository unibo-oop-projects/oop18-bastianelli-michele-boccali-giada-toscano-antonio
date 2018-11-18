package controller;

import common.CollisionEvent;
import common.UpdateEvent;
import enumerators.PlatformSize;
import enumerators.PlatformType;
import model.GameModel;
import model.PlatformModel;
import model.factories.AbstractFactory;
import view.EntityView;
import view.EntityViewImpl;
import view.GameView;

public class Platform extends AbstractEntity {
	
	private PlatformModel platformModel;
	private EntityView entityView;
	
	public Platform(PlatformType platformType) {
		GameController.getInstance();
		GameView.getInstance();
		GameModel.getInstance();
		
		platformModel = AbstractFactory.createPlatform(platformType, GameModel.getPlatformSet(), GameView.getScreenDimension(), GameController.getStep());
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
