package model.components;

import model.entities.EntityModel;

public abstract class AbstractMovement extends AbstractComponent implements Movement {

    private float speed;

    public AbstractMovement(final EntityModel owner, final float speed) {
        super(owner);
        this.speed = speed;
    }

    protected final float getSpeed() {
        return speed;
    }

    protected final void setSpeed(final float speed) {
        this.speed = speed;
    }

}
