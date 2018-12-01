package model.entities;

import enumerators.EntityType;
import model.physics.PhysicEntity;

public class PlatformModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.PLATFORM;
	
	public PlatformModel(String imageName, PhysicEntity physicEntity) {
		super(TYPE, physicEntity, imageName);
	}
}
