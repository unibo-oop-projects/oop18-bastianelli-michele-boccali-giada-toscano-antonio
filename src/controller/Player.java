package controller;

import common.CollisionEvent;
import common.InputEvent;
import common.UpdateEvent;
import enumerators.MovementDirection;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.FactoryPlayer;
import view.EntityViewImpl;

public class Player extends AbstractComandableEntity {
	
	public Player(PlayerCharacter character, Point2D position) {
		super();
		
		model = FactoryPlayer.getInstance().createPlayer(character, position);
		view = new EntityViewImpl(model);
	}
	
	void handleUpdateEvent(UpdateEvent event) {
		view.updateView();
	}
	
	@Override
	void handleCollisionEvent(CollisionEvent event) {
		// TODO Auto-generated method stub
		
	}

	@Override
	void handleInputEvent(InputEvent event) {
		if(event.getDirection() == MovementDirection.LEFT) {
			model.applyImpulse(new Point2D(-1, 0));
		}
		else if(event.getDirection() == MovementDirection.RIGHT) {
			model.applyImpulse(new Point2D(1, 0));
		}
	}

}
