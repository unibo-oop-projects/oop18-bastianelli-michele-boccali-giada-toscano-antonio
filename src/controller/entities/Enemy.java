package controller.entities;

import common.events.CollisionEvent;
import model.entities.EntityModel;
import view.entities.EntityView;

/**
 * Enemy controller.
 */
public class Enemy extends AbstractEntity {

    /**
     * Create a enemy.
     * @param model the entity model
     * @param view the entity view
     */
    public Enemy(final EntityModel model, final EntityView view) {
        super(model, view);
    }

    @Override
    protected void handleCollisionEvent(final CollisionEvent collisionEvent) {
        // TODO Auto-generated method stub
    }
}
