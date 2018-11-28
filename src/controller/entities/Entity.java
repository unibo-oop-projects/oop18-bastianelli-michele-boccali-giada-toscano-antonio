package controller.entities;

import org.jbox2d.dynamics.World;

import javafx.geometry.Point2D;
import view.entities.EntityView;

/**
 * Base interface implemented by the entity's controllers
 */
public interface Entity {
	
	/**
	 * @return the physic position of the entity got by the {@link World}
	 */
	public Point2D getPhysicPosition();
	
	/**
	 * @return the node position of the entity got by his view {@link EntityView}.
	 * The node position depends on the camera position and the physic position.
	 */
	public Point2D getViewPosition();

	
	public void updateEntity(); 
	
}
