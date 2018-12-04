package controller.entities;

import common.events.CollisionEvent;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.components.ComandableMovement;
import model.factories.AbstractFactory;
import view.entities.EntityViewImpl;

public class Player extends AbstractEntity  implements ComandableEntity {
	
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
	public void handleInputEvent(Point2D point) {
		//Log.add("Moving" + event.getDirection().toString());
		model.getComponent(ComandableMovement.class).move(point);
	}

}
