package model;

import java.util.HashMap;
import java.util.Map;

import org.jbox2d.callbacks.ContactImpulse;
import org.jbox2d.callbacks.ContactListener;
import org.jbox2d.collision.Manifold;
import org.jbox2d.collision.WorldManifold;
import org.jbox2d.dynamics.Body;
import org.jbox2d.dynamics.contacts.Contact;

import common.EventBusConnection;
import common.Log;
import controller.GameController;
import controller.entities.Entity;
import controller.entities.Player;
import enumerators.EntityType;
import model.components.CollisionImpl;

/**
 * Handle the collisions inside the game.
 */
public class CollisionHandler extends EventBusConnection implements ContactListener {
    
    private boolean postSolveNeeded = false;;
    
    // use to better calculate the collision side
    // private static final float DELTA_COLLISION = 10.0f;

    /**
     * Represents the collision sides based on the player position.
     */
    public enum CollisionSide {
        BOTTOM, OTHERS;
    }

    @Override
    public final void beginContact(final Contact contact) {
    }

    @Override
    public final void endContact(final Contact arg0) {
    }

    @Override
    public final void postSolve(final Contact contact, final ContactImpulse arg1) {
        if (postSolveNeeded) {
            applyCollisionEffects(contact);
        }
    }

    @Override
    public final void preSolve(final Contact contact, final Manifold manfold) {
        postSolveNeeded = false;
        final Map<EntityType, Entity> types = extractTypes(contact);

        if (types.containsKey(EntityType.PLAYER)) {
            final Player player = (Player) types.get(EntityType.PLAYER);
            if (types.containsKey(EntityType.PLATFORM)) {
                //playerAndPlatform(contact, checkCollisionSide(contact, player));
                setTraversable(contact, checkCollisionSide(contact, player));
                postSolveNeeded = true;
            } else if (types.containsKey(EntityType.COIN)) {
                Log.add("PLYER AND COIN");
                setTraversable(contact, checkCollisionSide(contact, player));
                applyCollisionEffects(contact);
                postSolveNeeded = false;
            }
        }
        types.clear();
    }

    private void playerAndPlatform(final Contact contact, final CollisionSide side) {
        if (side.equals(CollisionSide.BOTTOM)) {
            contact.setEnabled(true);
        } else {
            contact.setEnabled(false);
        }
    }

    private void playerAndCoin(final Contact contact, final CollisionSide side) {
        setTraversable(contact, side);
    }

    private void applyCollisionEffects(final Contact contact) {
        final Entity entityA = getEntity(contact.getFixtureA().getBody());
        final Entity entityB = getEntity(contact.getFixtureB().getBody());
        final CollisionSide collisionSide = checkCollisionSide(contact, recognizePlayer(entityA, entityB));
        if (entityA.getModel().contain(CollisionImpl.class)) {
            entityA.getModel().getComponent(CollisionImpl.class).applyCollisionEffect(entityB, collisionSide);
        }
        if (entityB.getModel().contain(CollisionImpl.class)) {
            entityB.getModel().getComponent(CollisionImpl.class).applyCollisionEffect(entityA, collisionSide);
        }
    }
    
    private void setTraversable(final Contact contact, final CollisionSide side) {
        if (side.equals(CollisionSide.BOTTOM)) {
            contact.setEnabled(true);
        } else {
            contact.setEnabled(false);
        }
    }

    private Map<EntityType, Entity> extractTypes(final Contact contact) {
        final Entity entityA = getEntity(contact.getFixtureA().getBody());
        final Entity entityB = getEntity(contact.getFixtureB().getBody());

        final Map<EntityType, Entity> types = new HashMap<>();
        types.put(entityA.getEntityType(), entityA);
        types.put(entityB.getEntityType(), entityB);
        return types;
    }

    private CollisionSide checkCollisionSide(final Contact contact, final Entity entity) {
        final WorldManifold worldManifold = new WorldManifold();
        contact.getWorldManifold(worldManifold);

        final boolean collidingBottom = isCollidingBottom(worldManifold.points[0].y, entity);

        if (collidingBottom) {
            return CollisionSide.BOTTOM;
        } else {
            return CollisionSide.OTHERS;
        }
    }

    /**
     * @param collisionY
     * @param entity
     * @return true if the entity is colliding on bottom side, false otherwise
     */
    private boolean isCollidingBottom(final float collisionY, final Entity entity) {
        return (collisionY <= entity.getModel().getBottomSide() && collisionY >= entity.getModel().getCenter().y);
    }

    private boolean isCollidingOverX(final float collisionX, final Entity entity) {
        return collisionX <= entity.getModel().getRightSide();
    }

    private Entity getEntity(final Body body) {
        return GameController.getInstance().getGameModel().getEntityFromBody(body);
    }

    private Entity recognizePlayer(final Contact contact) {
        final Entity entityA = getEntity(contact.getFixtureA().getBody());
        if (entityA.getEntityType().equals(EntityType.PLAYER)) {
            return entityA;
        } else {
            return getEntity(contact.getFixtureB().getBody());
        }
    }

    private Entity recognizePlayer(final Entity entityA, final Entity entityB) {
        if (entityA.getEntityType().equals(EntityType.PLAYER)) {
            return entityA;
        } else {
            return entityB;
        }
    }

}
