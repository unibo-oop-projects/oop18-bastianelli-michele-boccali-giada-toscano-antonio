package model.entities;

import enumerators.EntityType;
import model.physics.PhysicEntity;

public class PlatformModel extends AbstractEntityModel {

	private final static EntityType TYPE = EntityType.PLATFORM;
	
	public PlatformModel(PhysicEntity iPhysicEntity) {
		super(TYPE, iPhysicEntity);
	}
	
	@Override
	public String getImageName() {
		return "brick.png";
	}

}
