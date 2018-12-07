package model.entities;

import controller.entities.Player;
import enumerators.EntityType;
import enumerators.PlayerCharacter;
import model.components.ComandableMovement;
import model.components.JumpImpl;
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
	 * PLayer model constructor.
	 * @param character
	 * 			the specific player character
	 * @param physicEntity
	 * 			the physic body of the entity
	 */
	public PlayerModel(final PlayerCharacter character, final PhysicEntity physicEntity) {
		super(TYPE, character, physicEntity);
	}
	
	/**
	 * Add the movement component with the default movement speed.
	 */
	protected void addDefaultMovement() {
		add(new ComandableMovement(this, DEFAULT_SPEED));
	}
	
	/**
	 * Add the jump component with the default jump value.
	 */
	protected void addDefaultJump() {
		add(new JumpImpl(this, DEFAULT_JUMP));
	}
	
	
	
}
