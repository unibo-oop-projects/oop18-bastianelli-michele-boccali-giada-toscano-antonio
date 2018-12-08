package model.components;

import common.Log;
import controller.entities.Entity;

public class AttackImpl implements Attack {

    private final int attackValue;

    public AttackImpl(final int attackValue) {
        this.attackValue = attackValue;
    }

    @Override
    public final void applyDamage(final Entity entity) {
        Log.add("ATTACK");
        if (entity.getModel().contain(LifeImpl.class)) {
            entity.getModel().getComponent(LifeImpl.class).decreaseLife(attackValue);
        }
    }
}
