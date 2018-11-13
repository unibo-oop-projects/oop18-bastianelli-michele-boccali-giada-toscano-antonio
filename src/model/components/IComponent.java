package model.components;

import model.EntityModel;

/**
 *	Represents a component that can be contained in one entity.
 *	Components can have many different behaviours.
 */
public interface IComponent {

	/**
	 * Set the component's owner. A component can have only ONE owner.
	 * @param owner 
	 * 			the EntityModel that will own the component
	 */
	public void setOwner(EntityModel owner);
	
	/**
	 * Remove the actually owner
	 */
	public void removeOwner();
	
	/**
	 * @return
	 * 			the owner
	 */
	public EntityModel getOwner();
	
	/**
	 * Update the component according to its behaviour
	 */
	public void update();
}
