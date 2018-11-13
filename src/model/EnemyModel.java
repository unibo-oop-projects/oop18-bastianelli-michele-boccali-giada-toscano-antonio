package model;

import enumerators.EntityType;
import model.physics.PhysicEntity;

public class EnemyModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.ENEMY;
	
	public EnemyModel(PhysicEntity physicEntity) {
		super(TYPE, physicEntity);
	}

}
