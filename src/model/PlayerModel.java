package model;

import enumerators.EntityType;
import model.components.PlayerMovement;
import model.physics.PhysicEntity;
import model.physics.Speed;

public class PlayerModel extends AbstractEntityModel {

	private static final EntityType TYPE = EntityType.PLAYER;
	
	public PlayerModel(Speed speed, PhysicEntity iPhysicEntity) {
		super(TYPE, iPhysicEntity);
		this.add(new PlayerMovement(speed));
	}

}
