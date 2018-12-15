package model.entities;

import enumerators.EntityType;
import enumerators.PlatformType;
import model.physics.PhysicEntity;

/**
 * Model implementation of a platform.
 */
public class PlatformModel extends AbstractEntityModel {

    private static final EntityType TYPE = EntityType.PLATFORM;

    /**
     * @param character the platform character
     * @param physicEntity the physic model of the entity
     */
    public PlatformModel(final PlatformType character, final PhysicEntity physicEntity) {
        super(TYPE, character, physicEntity);
    }

}
