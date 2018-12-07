package model.components;

import java.util.function.Consumer;

import controller.entities.Entity;

public class CollisionImpl implements Collision {

	private Consumer<Entity> consumer;

	/**
	 * @param consumer
	 * 			the function to apply on the collided body
	 */
	public CollisionImpl(final Consumer<Entity> consumer) {
		this.consumer = consumer;
	}

	@Override
	public final void applyCollisionEffect(final Entity entity) {
		consumer.accept(entity);
	}

}
