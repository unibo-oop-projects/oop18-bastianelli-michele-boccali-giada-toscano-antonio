package model.entities;

import enumerators.EnemyCharacter;
import enumerators.EntityType;
import model.physics.PhysicEntity;

public class EnemyModel extends AbstractEntityModel {

	private static final EntityType TYPE = EntityType.ENEMY;
	
	
	public EnemyModel(final EnemyCharacter character, final PhysicEntity physicEntity) {
		super(TYPE, character, physicEntity);

	}

}
