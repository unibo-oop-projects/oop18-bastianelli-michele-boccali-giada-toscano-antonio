package model.physics;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.Body;
import org.jbox2d.dynamics.World;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

/**
 * Models the entity model
 */
public interface PhysicEntity {
	
	/**
	 * @return the physic body of the entity
	 */
	Body getBody();
	
    /**
     * 
     * @return The position
     */
    Point2D getPosition();

    /**
     * 
     * @return The size of the body. Entity bodies are all approximated as rectangles.
     */
    Dimension2D getDimension();

    /**
     * 
     * @param velocity
     *            The velocity vector
     */
    void setLinearVelocity(Point2D velocity);

    /**
     * 
     * @return The velocity vector
     */
    Point2D getLinearVelocity();

    /**
     * 
     * @param impulse
     *            The impulse vector
     */
    void applyImpulse(Point2D impulse);
    
    /**
     * @param force
     * 			The force vector to be applied
     */
    void applyForce(Vec2 force, Vec2 point);

    /**
     * The gravity scale will be multiplied by the gravity to decide how much it should influence this body.
     * 
     * @param scale
     *            The factor.
     */
    void setGravityScale(double scale);

    /**
     * @return true if the body is solid, rigid, cannot be passed through
     */
    boolean isSolid();
    
    /**
     * @param allowSleep
     * 			Define is the entity can sleep and not updated by the physic world
     */
    void setToSleep(boolean allowSleep);
    
    /**
     * @return true if the physic entity is actually sleeping
     */
    boolean isSleeping();

    void removeBodyFromWorld(World world);
}
