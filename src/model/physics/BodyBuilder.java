package model.physics;

import org.jbox2d.dynamics.Body;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

/**
 * Builder for {@link PhysicEntity}.
 */
public interface BodyBuilder {
    /**
     * @param position
     *            The position of the center of the body
     * @return The {@link BodyBuilder} instance.
     */
    BodyBuilder position(Point2D position);

    /**
     * @param size
     *            Size of the body bounding box.
     * @return The {@link BodyBuilder} instance.
     */
    BodyBuilder size(Dimension2D size);

    /**
     * A body not subject to forces will not respond to forces nor impulses and won't be pushed by other bodies.
     * This includes the normal force so the body will be able to pass through others and it's especially
     * true for collisions with other bodies of the same type and / or unmoveable ones.
     * 
     * Defaults to true.
     * 
     * @param opt
     *            Set to false to disable forces for this body.
     * @return The {@link BodyBuilder} instance.
     */
    BodyBuilder subjectToForces(boolean isSubjectToForces);

    /**
     * Defaults to true.
     * 
     * @param isSolid
     *            A non-solid body can pass through other bodies and vice-versa.
     * @return The {@link BodyBuilder} instance.
     */
    BodyBuilder solid(boolean isSolid);

    /**
     * Defaults to true.
     * 
     * @param moveable
     *            If false the body won't move from its position.
     * @return The {@link BodyBuilder} instance.
     */
    BodyBuilder moveable(boolean moveable);

    /**
     * @param friction
     *            The friction applied during contact with other bodies.
     * @return The {@link BodyBuilder} instance.
     */
    BodyBuilder friction(double friction);
    
    /**
     * @param density
     * 			The body density to be applied.
     * @return The {@link BodyBuilder} instance.
     */
    BodyBuilder density(double density);
    
    /**
     * @param restitution
     * @return The {@link BodyBuilder} instance.
     */
    BodyBuilder restitution(double restitution);
    
    
    /**
     * @param allowedToSleep
     * 			Define if the physic entity is allowed to sleep.
     * @return
     */
    BodyBuilder allowedToSleep(boolean allowedToSleep);

    /**
     * @return The built {@link PhysicEntity} instance.
     */
    Body build();
}
