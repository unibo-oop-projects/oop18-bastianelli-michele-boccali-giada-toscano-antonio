package controller.entities;

import common.events.CollisionEvent;
import common.events.InputEvent;
import common.events.UpdateEvent;
import enumerators.MovementDirection;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.components.ComandableMovement;
import model.factories.AbstractFactory;
import view.EntityViewImpl;

public class Player extends AbstractComandableEntity {
	
	public Player(PlayerCharacter character, Point2D position) {
		super();
		model = AbstractFactory.createPlayer(character, position);
		view = new EntityViewImpl(model);
		view.fitViewToDimension(true);
	}

	@Override
	void handleUpdateEvent(UpdateEvent updateEvent) {
		view.updateView();
	}

	@Override
	void handleCollisionEvent(CollisionEvent event) {
		
	}

	@Override
	void handleInputEvent(InputEvent event) {
		model.getComponent(ComandableMovement.class).move(MovementDirection.LEFT);
	}

}
