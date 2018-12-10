package controller.entities;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.Body;

import com.google.common.eventbus.Subscribe;

import common.EventBusConnection;
import common.Log;
import common.events.CollisionEvent;
import controller.GameController;
import enumerators.EntityType;
import model.entities.EntityModel;
import model.physics.Size2D;
import view.entities.EntityView;

/**
 * This Entity can handle multiple type of events. Call the super() constructor
 * to register on the bus.
 */
public abstract class AbstractEntity extends EventBusConnection implements Entity {

    private final EntityModel model;
    private final EntityView view;
    private boolean alive;

    public AbstractEntity(final EntityModel model, final EntityView view) {
        super();
        this.model = model;
        this.view = view;
        this.alive = true;
    }

    /**
     * @param collisionEvent is received when a collision occurs.
     */
    @Subscribe
    protected abstract void handleCollisionEvent(CollisionEvent collisionEvent);

    @Override
    public final void updateEntity() {
        model.update();
//
//        if (!model.isAlive() && alive) {
//            Log.add("I AM DEAD");
//            alive = false;
//            GameController.getInstance().getGameModel().addEntityToDestroy(this);
//        }
        view.updateView();
    }

    @Override
    public final EntityModel getModel() {
        return model;
    }

    @Override
    public final EntityView getView() {
        return view;
    }

    @Override
    public final EntityType getEntityType() {
        return model.getEntityType();
    }

    @Override
    public final Vec2 getPhysicPosition() {
        return model.getPhysicPosition();
    }

    @Override
    public final Vec2 getViewPosition() {
        return view.getViewPosition();
    }

    @Override
    public final Size2D getDimension() {
        return model.getDimension();
    }

    @Override
    public final Body getBody() {
        return model.getPhysicEntity().getBody();
    }

    @Override
    public final void destroy() {
        Log.add(this.getClass() + " destroyed");
        this.unregister();
        model.destroyModel();
        view.remove();
        GameController.getInstance().getGameModel().addEntityToDestroy(this);
    }

    @Override
    public final boolean isAlive() {
        return model.isAlive();
    }
}
