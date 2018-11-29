package model.entities;

import enumerators.EntityType;
import model.physics.PhysicEntity;

public class PlatformModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.PLATFORM;
	
	public PlatformModel(PhysicEntity physicEntity, String imageName) {
		super(TYPE, physicEntity, imageName);
	}
}
