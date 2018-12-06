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
	@Deprecated
	public PlayerModel(final PlayerCharacter character, final float speed, final float jumpHeight, final PhysicEntity physicEntity) {
		super(TYPE, character, physicEntity);
	}

	/**
	 * @param character
	 * 			the specific player character
	 * @param physicEntity
	 */
	public PlayerModel(final PlayerCharacter character, final PhysicEntity physicEntity) {
		super(TYPE, character, physicEntity);
	}
	
	protected void addDefaultMovement() {
		add(new ComandableMovement(this, DEFAULT_SPEED));
	}
	
	protected void addDefaultJump() {
		add(new Jump(this, DEFAULT_JUMP));
	}
	
	
	
}
