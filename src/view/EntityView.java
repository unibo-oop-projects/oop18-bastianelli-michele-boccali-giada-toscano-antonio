package view;

import javafx.geometry.Point2D;
import javafx.scene.Node;


/**
 * EntityView represent the view of the game entities and contain all the variables used to visualise the entity.
 * @author Chris
 * 
 */
public interface EntityView {
	
	/**
	 * @return the Node that represents the player into the game
	 */
	public Node getView();
	
	/**
	 * @return true is the view is actually shown into the game, false otherwise
	 */
	public boolean isVisible();
	
	/**
	 * @param bool change the player's view visibility inside the game
	 */
	public void setVisible(boolean bool);
	
	/**
	 * update player's position by using the coordinates contained into the player's model
	 */
	public void updateView(Point2D coordinates);
}
