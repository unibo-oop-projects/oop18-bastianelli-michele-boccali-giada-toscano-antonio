package model.components;

/**
 * Represents the entity's life.
 */
public interface Life extends Component {
	
	/** 
	 * Return the life
	 * @return the life associated to an entity
	 */
	public int getLife();
	
	/** 
	 * Set the life
	 * @param life
	 * 			the entity's life
	 */
	public void setLife(int life);
	
	/**	
	 * Increase the entity's life (not more than the max life allowed)
	 * @param lifeToAdd
	 */
	public void increaseLife(int lifeToAdd);
	
	/** 
	 * Decrease the entity's life
	 * @param lifeToRemove
	 * 			how much life to remove
	 * @return true if the entity is still alive, false otherwise
	 */
	public boolean decreaseLife(int lifeToRemove);
}
