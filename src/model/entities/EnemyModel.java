package model.entities;

import enumerators.EnemyCharacter;
import enumerators.EntityType;
import model.physics.PhysicEntity;

public class EnemyModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.ENEMY;
	
	
	public EnemyModel(EnemyCharacter character, PhysicEntity physicEntity) {
		super(TYPE, character, physicEntity);
		
//		this.add(new AbstractCollisionEffect() {
//			
//			@Override
//			public void applyCollisionEffect(Entity entity) {
//				System.out.println("Collisione");
//			}
//		});

	}

}
