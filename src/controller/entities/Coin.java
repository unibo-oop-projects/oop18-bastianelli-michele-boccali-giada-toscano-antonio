package controller.entities;

import common.events.CollisionEvent;
import model.entities.EntityModel;
import view.entities.EntityView;

/**
 * A new entity of Coin type.
 */
public class Coin extends AbstractEntity {

    /**
     * Creates a new coin and adds it to the view.
     * 
     * @param the coinType
     */
    public Coin(final EntityModel model, final EntityView view) {
        super(model, view);
    }

    @Override
    protected void handleCollisionEvent(final CollisionEvent collisionEvent) {
        

    }

}
