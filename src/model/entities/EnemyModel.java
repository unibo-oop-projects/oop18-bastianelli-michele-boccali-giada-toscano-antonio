package model.entities;

import common.Log;
import controller.entities.AbstractComandableEntity;
import enumerators.EntityType;
import model.components.AbstractCollisionEffect;
import model.physics.PhysicEntity;

public class EnemyModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.ENEMY;
	
	
	public EnemyModel(String imageName, PhysicEntity physicEntity) {
		super(TYPE, physicEntity, imageName);
		
		this.add(new AbstractCollisionEffect() {
			
			@Override
			public void applyCollisionEffect(AbstractComandableEntity entity) {
				Log.add("Collisione");
			}
		});
	}

}
