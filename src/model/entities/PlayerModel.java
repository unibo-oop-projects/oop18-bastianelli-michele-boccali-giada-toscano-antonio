package model.entities;

import controller.entities.Player;
import enumerators.EntityType;
import enumerators.PlayerCharacter;
import model.components.ComandableMovement;
import model.components.Jump;
import model.physics.PhysicEntity;

/**
 * PlayerModel to be used inside a {@link Player}.
 * Contain a {@link ComandableMovement} by default.
 */
public class PlayerModel extends AbstractEntityModel {

	private static final EntityType TYPE = EntityType.PLAYER;
	private static final float DEFAULT_SPEED = 2;
	private static final float DEFAULT_JUMP = 60;

	/**
	 * @param character
	 * 			the specific player character
	 * @param speed
	 * 			the custom speed of the entity
	 * @param physicEntity
	 */
	public PlayerModel(final PlayerCharacter character, final float speed, final float jumpHeight, final PhysicEntity physicEntity) {
		super(TYPE, character, physicEntity);
		addMovement(speed);
		addJump(jumpHeight);
	}

	/**
	 * No speed selected, the default speed will be used.
	 * @param character
	 * 			the specific player character
	 * @param physicEntity
	 */
	public PlayerModel(final PlayerCharacter character, final PhysicEntity physicEntity) {
		super(TYPE, character, physicEntity);
		addMovement(DEFAULT_SPEED);
		addJump(DEFAULT_JUMP);
	}
	
	
	private void addMovement(final float speed) {
		this.add(new ComandableMovement(this, speed));
	}
	
	private void addJump(final float jumpHeight) {
		this.add(new Jump(jumpHeight, this));
	}
}
