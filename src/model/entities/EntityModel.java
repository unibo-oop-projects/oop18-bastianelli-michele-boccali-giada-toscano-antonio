package model.entities;

import enumerators.EntityType;
import enumerators.Type;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.components.Component;
import model.physics.PhysicEntity;

/**
 * Represents a base interface for each game object to be create into the game.
 */
public interface EntityModel {
	
	/**
	 * @return
	 * 		the {@link EntityType} of the entity
	 */
	EntityType getEntityType();
	
//	/**
//	 * Set the image name
//	 * @param imageName
//	 * 			is the image name associated to this entity
//	 */
//	@Deprecated
//	void setImageName(String imageName);
//
//	/**
//	 * @return the image name
//	 */
//	@Deprecated
//	String getImageName();
	
	/**
	 * @return the {@link PhysicEntity}
	 */
	PhysicEntity getPhysicEntity();

	/**
	 * Add a component (a behavior) to the entity
	 * @param component
	 * 			is the {@link Component} that must be contained into the entity
	 */
	void add(Component component);
	
	/**
	 * Get the requested component
	 * @param component
	 * 			the component Class
	 * @return the requested component
	 */
	<C extends Component> C getComponent(Class<C> component);
	
	/**
	 * Update all entity components
	 */
	void update();

	/**
	 * Get the physic position of the entity
	 * @return a {@link Point2D} of the physic position of the entity
	 */
	Point2D getPhysicPosition();
	
	/**
	 * Get the dimension of the entity
	 * @return the {@link Dimension2D} of the entity
	 */
	Dimension2D getDimension();
	
	/**
	 * @return
	 */
	Type getSpecificType();
}
