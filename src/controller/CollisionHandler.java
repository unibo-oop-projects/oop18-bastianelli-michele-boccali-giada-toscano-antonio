package controller;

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
import controller.entities.Entity;
import controller.entities.Player;
import enumerators.EntityType;
import model.components.CollisionImpl;

/**
 *	Handle the collisions inside the game.
 */
public class CollisionHandler extends EventBusConnection implements ContactListener {

	// use to better calculate the collision side
	private static final float DELTA_COLLISION = 10.0f;
	private boolean beginNeeded = false;
	private boolean postSolveNeeded = false;
	
	/**
	 *	Represents the collision sides
	 */
	public enum CollisionSide {
		BOTTOM, OTHERS;
	}
	
	@Override
	public void beginContact(final Contact contact) {
		//gestire collisioni coi nemici
	}

	@Override
	public void endContact(final Contact arg0) {
	}

	@Override
	public final void postSolve(final Contact contact, final ContactImpulse arg1) {
		beginNeeded = true;
		if (postSolveNeeded) {
			final Entity entityA = getEntity(contact.getFixtureA().getBody());
			final Entity entityB = getEntity(contact.getFixtureB().getBody());
			if (entityA.getModel().contain(CollisionImpl.class)) {
				entityA.getModel().getComponent(CollisionImpl.class).applyCollisionEffect(entityB);
			}
			if (entityB.getModel().contain(CollisionImpl.class)) {
				entityB.getModel().getComponent(CollisionImpl.class).applyCollisionEffect(entityA);
			}
		}
	}

	@Override
	public final void preSolve(final Contact contact, final Manifold manfold) {

		final Map<EntityType, Entity> types = extractTypes(contact);

		if (types.containsKey(EntityType.PLAYER)) {
			final Player player = (Player) types.get(EntityType.PLAYER);
			if (types.containsKey(EntityType.PLATFORM)) {
				Log.add("PLAYER + PLATFORM");
				postSolveNeeded = true;
				beginNeeded = false;
				playerAndPlatform(contact, checkCollisionSide(contact, player));
			}
		}
	}

	
	private void playerAndPlatform(final Contact contact, final CollisionSide side) {
//		Log.add(side.toString());
		switch (side) {
		case BOTTOM:
			contact.setEnabled(true);
			break;
		default:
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
//		Log.add("COLLISION Y: " + collisionY);
//		Log.add("COORD TOP Y: " + entity.getTopSide());
//		Log.add("COORD BOTTOM Y: " + entity.getBottomSide());
		return (collisionY <= entity.getModel().getBottomSide() && collisionY >= entity.getModel().getCenter().y);
	}
	
	private boolean isCollidingOverX(final float collisionX, final Entity entity) {
		return collisionX <= entity.getModel().getRightSide();
	}
	
	private Entity getEntity(final Body body) {
		return GameController.getInstance().getGameModel().getEntityFromBody(body);
	}
	
}