package model.entities;

import enumerators.EntityType;
import enumerators.PlatformType;
import model.physics.PhysicEntity;

public class PlatformModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.PLATFORM;
	
	public PlatformModel(PlatformType character, PhysicEntity physicEntity) {
		super(TYPE, character, physicEntity);
	}
}
