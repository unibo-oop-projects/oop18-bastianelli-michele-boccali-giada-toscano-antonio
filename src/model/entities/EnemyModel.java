package model.entities;

import enumerators.EntityType;
import model.physics.PhysicEntity;

public class EnemyModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.ENEMY;
	
	
	public EnemyModel(String imageName, PhysicEntity physicEntity) {
		super(TYPE, physicEntity, imageName);
		
//		this.add(new AbstractCollisionEffect() {
//			
//			@Override
//			public void applyCollisionEffect(Entity entity) {
//				System.out.println("Collisione");
//			}
//		});

	}

}
