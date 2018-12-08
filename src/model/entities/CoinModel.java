package model.entities;

import enumerators.EntityType;
import enumerators.SpecificType;
import model.physics.PhysicEntity;

public class CoinModel extends AbstractEntityModel {

    private static final EntityType TYPE = EntityType.COIN;

    public CoinModel(final SpecificType type, final PhysicEntity physicEntity) {
        super(TYPE, type, physicEntity);
    }

}
