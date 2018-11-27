package controller.entities;

import common.events.CollisionEvent;
import common.events.UpdateEvent;
import controller.GameController;
import enumerators.PlatformType;
import model.entities.EntityModel;
import model.entities.PlatformModel;
import model.factories.AbstractFactory;
import view.EntityView;
import view.EntityViewImpl;
import view.GameView;

public class Platform extends AbstractEntity {

	
	public Platform(PlatformType platformType) {
		
		model = AbstractFactory.createPlatform(platformType, GameController.getInstance().getGameModel().getPlatformSet(), GameController.getInstance().getStep());
		view = new EntityViewImpl(model);
		
	}
	
	@Override
	void handleUpdateEvent(UpdateEvent updateEvent) {
		
	}

	@Override
	void handleCollisionEvent(CollisionEvent collisionEvent) {
		// TODO Auto-generated method stub

	}

	public EntityView getView() {
		return view;
	}

	public EntityModel getModel() {
		return model;
	}
	

}
