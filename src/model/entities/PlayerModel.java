package model.entities;

import controller.entities.Player;
import enumerators.EntityType;
import model.components.ComandableMovement;
import model.physics.PhysicEntity;

/**
 * PlayerModel to be used inside a {@link Player}.
 * Contain a {@link ComandableMovement} by default.
 */
public class PlayerModel extends AbstractEntityModel {

	private static final EntityType TYPE = EntityType.PLAYER;
	private static final float DEFAULT_SPEED = 1;
	

	/**
	 * @param imageName
	 * 			image to display the entity
	 * @param speed
	 * 			the custom speed of the entity
	 * @param physicEntity
	 */
	public PlayerModel(String imageName, float speed, PhysicEntity physicEntity) {
		super(TYPE, physicEntity, imageName);
		addMovement(speed);
	}

	/**
	 * No speed selected, will be used the default speed.
	 * @param imageName
	 * 			image to display the entity
	 * @param physicEntity
	 */
	public PlayerModel(String imageName, PhysicEntity physicEntity) {
		super(TYPE, physicEntity, imageName);
		addMovement(DEFAULT_SPEED);
	}
	
	private void addMovement(float speed) {
		this.add(new ComandableMovement(this, speed));
	}
}
