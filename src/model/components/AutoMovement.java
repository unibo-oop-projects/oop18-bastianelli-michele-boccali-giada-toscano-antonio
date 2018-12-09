package model.components;

import org.jbox2d.common.Vec2;

import model.entities.EntityModel;

public class AutoMovement extends AbstractComponent implements UpdableComponent {

    private final Vec2 speed;
    private final double surfaceWidth;

    /**
     * @param owner        owner entity of the component
     * @param speed        speed of the movement
     * @param surfaceWidth the width of the surface where to walk
     */
    public AutoMovement(final EntityModel owner, final Vec2 speed, final double surfaceWidth) {
        super(owner);
        this.speed = speed;
        this.surfaceWidth = surfaceWidth;
    }

    @Override
    public void update() {

    }

}
