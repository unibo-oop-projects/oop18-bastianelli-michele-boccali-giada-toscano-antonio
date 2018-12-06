package controller.entities;

import com.google.common.eventbus.Subscribe;

import common.events.CollisionEvent;
import common.events.JumpEvent;
import common.events.MovementEvent;
import model.components.ComandableMovement;
import model.components.Jump;
import model.entities.EntityModel;
import view.entities.EntityView;

public class Player extends AbstractEntity implements ComandableEntity {

	public Player(final EntityModel model, final EntityView view) {
		super(model, view);
	}

	@Override
	public final void updateEntity() {
		this.getView().updateView();
	}

	@Override
	protected void handleCollisionEvent(final CollisionEvent event) {

	}

	@Subscribe
	public final void handleInputEvent(final MovementEvent event) {
		this.getModel().getComponent(ComandableMovement.class).move(event.getMovementValue());
	}
	
	@Subscribe
	public final void handleJumpEvent(final JumpEvent event) {
		this.getModel().getComponent(Jump.class).jump();
//		Log.add("JUMP");
	}

}