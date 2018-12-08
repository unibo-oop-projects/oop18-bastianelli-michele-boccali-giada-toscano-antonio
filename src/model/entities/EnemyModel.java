package model.entities;

import enumerators.EnemyCharacter;
import enumerators.EntityType;
import model.CollisionHandler.CollisionSide;
import model.components.AttackImpl;
import model.components.CollisionImpl;
import model.components.JumpImpl;
import model.components.LifeImpl;
import model.physics.PhysicEntity;

public class EnemyModel extends AbstractEntityModel {

    private static final EntityType TYPE = EntityType.ENEMY;
    private static final float DEFAULT_BOUNCE = 100.0f;
    private static final int DEFAULT_LIFE = 1;

    public EnemyModel(final EnemyCharacter character, final PhysicEntity physicEntity) {
        super(TYPE, character, physicEntity);
    }

    protected void addDefaultLife() {
        this.add(new LifeImpl(this, DEFAULT_LIFE, DEFAULT_LIFE, DEFAULT_LIFE));
    }

    /**
     * Add the default collision effect that will do the other entity bounce away.
     */
    protected void addDefaultCollisionEffect() {
        this.add(new CollisionImpl((e, s) -> {
            if (e.getEntityType().equals(EntityType.PLAYER)) {
                // if the player collided from his bottom side
                if (s.equals(CollisionSide.BOTTOM) && e.getModel().contain(JumpImpl.class)) {
                    e.getModel().getComponent(JumpImpl.class).jumpFromExternalForce(DEFAULT_BOUNCE);
                } else {
                    //
                    if (this.contain(AttackImpl.class)) {
                        this.getComponent(AttackImpl.class).applyDamage(e);
                    }
                }
            }
        }));
    }

}
