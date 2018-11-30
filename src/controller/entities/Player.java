package controller.entities;

import common.Log;
import common.events.CollisionEvent;
import common.events.InputEvent;
import controller.GameController;
import enumerators.MovementDirection;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.components.ComandableMovement;
import model.factories.AbstractFactory;
import view.entities.EntityViewImpl;

public class Player extends AbstractComandableEntity {
	
	public Player(PlayerCharacter character, Point2D position) {
		super();
		model = AbstractFactory.createPlayer(character, position);
		view = new EntityViewImpl(model);
		view.fitViewToDimension(true);
	}

	@Override
	public
	void updateEntity() {
		view.updateView();
	}

	@Override
	protected void handleCollisionEvent(CollisionEvent event) {
		
	}

	@Override
	public void handleInputEvent(InputEvent event) {
		Log.add("Moving");
		model.getComponent(ComandableMovement.class).move(MovementDirection.LEFT);
	}

	@Override
	public void handleMoveEvent(MovementDirection direction) {
		model.getComponent(ComandableMovement.class).move(direction);
		Log.add("Moving" + direction);
		
	}

}
