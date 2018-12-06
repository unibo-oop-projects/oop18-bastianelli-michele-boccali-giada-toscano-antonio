package controller;

/**
 * Handles score, coins and the max height reached.
 */
public interface HUD {

	/**
	 * Add some value to the score
	 * @param score to add.
	 */
	void addScore(int score);
	
	/**
	 * Returns the player score
	 * @return score
	 */
	int getScore();
	
	/**
	 * Reset the score to 0.
	 */
	void resetScore();
	
	/**
	 * Add coins to the actual value.
	 * @param coins to add.
	 */
	void addCoins(int coins);
	
	/**
	 * Remove coins to the actual value.
	 * @param coins to remove.
	 */
	void removeCoins(int coins);
	
	/**
	 * Returns the coins the player already got. 
	 * @return coins available
	 */
	int getCoins();
	
	/**
	 * Sets the max height reached.
	 * @param currentY - height reached
	 */
	void setMaxHeight(double maxHeighyìt);
	
	/**
	 * Returns the greatest height the player has reached.
	 * @return the max height reached
	 */
	double getMaxHeight();
	
}
