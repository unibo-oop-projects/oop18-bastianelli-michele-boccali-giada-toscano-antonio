package model.entities;

import enumerators.EntityType;
import enumerators.PlatformType;
import model.physics.PhysicEntity;

public class PlatformModel extends AbstractEntityModel {

    private final static EntityType TYPE = EntityType.PLATFORM;

    public PlatformModel(final PlatformType character, final PhysicEntity physicEntity) {
        super(TYPE, character, physicEntity);
    }

}
