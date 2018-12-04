package model.entities;

import enumerators.EntityType;
import model.components.ComandableMovement;
import model.physics.PhysicEntity;

public class PlayerModel extends AbstractEntityModel {

	private static final EntityType TYPE = EntityType.PLAYER;
	
	@Deprecated
	public PlayerModel(float speed, PhysicEntity iPhysicEntity) {
		super(TYPE, iPhysicEntity);
		this.add(new ComandableMovement(this, speed));
	}
	
	public PlayerModel(float speed, PhysicEntity iPhysicEntity, String imageName) {
		super(TYPE, iPhysicEntity, imageName);
		this.add(new ComandableMovement(this, speed));
	}

}
