package common.events;

import controller.entities.Entity;
import controller.entities.Player;
import model.CollisionHandler.CollisionSide;

public class CollisionEvent implements Event {

    private final CollisionSide collisionSide;
    private final Player player;
    private final Entity entityB;

    public CollisionEvent(final Player player, final Entity entityB, final CollisionSide collisionSide) {
        this.player = player;
        this.entityB = entityB;
        this.collisionSide = collisionSide;
    }

    public CollisionSide getCollisionSide() {
        return collisionSide;
    }

    public Player getPlayer() {
        return player;
    }

    public Entity getEntityB() {
        return entityB;
    }

}
