package view.entities;

import javafx.geometry.Point2D;
import javafx.scene.image.ImageView;

/**
 * EntityView represent the view of the game entities and contain all the variables used to visualise the entity.
 * 
 */
public interface EntityView {
	
	/**
	 * @return the {@link ImageView} that represents the player into the game
	 */
	public ImageView getImage();
	
	/**
	 * @return the node position
	 */
	public Point2D getViewPosition();
	
	/**
	 * @param preserveRatio
	 * 				used to preserve the image ratio width x height
	 */
	public void fitViewToDimension(boolean preserveRatio);
	
	/**
	 * update the node position by getting the entity's position from the physic world, 
	 * according to the camera position of the view.
	 */
	public void updateView();
	
	/**
	 * remove the node from the visible view
	 */
	public void hide();
	
	/**
	 * add the node into the visible view
	 */
	public void show();
}
