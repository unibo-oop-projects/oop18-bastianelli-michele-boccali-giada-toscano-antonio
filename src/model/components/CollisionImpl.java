package model.components;

import java.util.function.BiConsumer;

import controller.CollisionHandler.CollisionSide;
import controller.entities.Entity;

public class CollisionImpl implements Collision {

	private final BiConsumer<Entity, CollisionSide> consumer;

	/**
	 * @param consumer
	 * 			the function to apply on the collided body
	 */
	public CollisionImpl(final BiConsumer<Entity, CollisionSide> consumer) {
		this.consumer = consumer;
	}

	@Override
	public final void applyCollisionEffect(final Entity entity, CollisionSide collisionSide) {
		consumer.accept(entity, collisionSide);
	}

}
