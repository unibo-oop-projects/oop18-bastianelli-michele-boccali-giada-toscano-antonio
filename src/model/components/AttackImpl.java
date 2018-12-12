package model.components;

import model.entities.EntityModel;

public class AttackImpl implements Attack {

    private final int attackValue;

    public AttackImpl(final int attackValue) {
        this.attackValue = attackValue;
    }

    @Override
    public final void applyDamage(final EntityModel entity) {
        if (entity.contain(LifeImpl.class)) {
            entity.getComponent(LifeImpl.class).decreaseLife(attackValue);
        }
    }
}
