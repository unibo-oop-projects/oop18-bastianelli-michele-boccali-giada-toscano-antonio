package model.components;

import org.jbox2d.common.Vec2;

import model.entities.EntityModel;

/**
 * Move when requested.
 */
public class ComandableMovement extends AbstractMovement {

    public ComandableMovement(final EntityModel owner, final float speed) {
        super(owner, speed);
    }

    public final void move(final Vec2 point) {
        final Vec2 moVec2 = point.mul(this.getSpeed());
        this.getOwner().getPhysicEntity().applyImpulse(moVec2);
    }
}
