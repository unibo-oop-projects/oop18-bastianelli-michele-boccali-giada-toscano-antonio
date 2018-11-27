package model.entities;

import controller.entities.AbstractComandableEntity;
import enumerators.EntityType;
import model.components.AbstractCollisionEffect;
import model.physics.PhysicEntity;

public class EnemyModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.ENEMY;
	
	public EnemyModel(PhysicEntity physicEntity) {
		super(TYPE, physicEntity);
		
		this.add(new AbstractCollisionEffect() {
			
			@Override
			public void applyCollisionEffect(AbstractComandableEntity entity) {
				System.out.println("Collisione");
			}
		});
	}

}
