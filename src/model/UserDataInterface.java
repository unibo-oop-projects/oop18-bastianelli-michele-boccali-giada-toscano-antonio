package model;

import java.util.HashSet;
import java.util.Set;

import enumerators.Level;
import enumerators.PlayerCharacter;

public interface UserDataInterface {

	/**
	 * @return number of level unlocked by the user
	 */
	public Level getLevel();
	
	/**
	 * Set the number of levels unlocked by the user
	 * @param level : the number of the level unlocked
	 */
	public void setLevel(Level level);

	/**
	 * @return max score reached by the user
	 */
	public double getScore();

	/**
	 * Set new score only if upper than actual score
	 * @param score
	 */
	public void setScore(double score);

	/**
	 * Get the unlocked characters
	 * @return an HashSet of characters
	 */
	public HashSet<PlayerCharacter> getCharacters();

	/**
	 * Get the current character selected
	 * @return the selected character
	 */
	public PlayerCharacter getCurrentCharacter();
	
	/**
	 * Set the selected character as current character
	 * @param currentCharacter : the character selected
	 */
	public void setCurrentCharacter(PlayerCharacter currentCharacter);

	/**
	 * Get the coin owned by the user
	 * @return coin owned
	 */
	public double getCoin();

	/**
	 * Set coin value
	 * @param coin : the new coin value, must be not negative
	 */
	public void setCoin(double coin);
	
	/**
	 * Add coin to the actual coin owned
	 * @param coin : the new coin value, must be not negative
	 */
	public void addCoin(double coin);
	
	/**
	 * Subtrat coin to the actual coin owned
	 * @param coin : the new coin value, must be not negative
	 */
	public void subtractCoin(double coin);
	
	/**
	 * Set PlayerCharacters
	 * @param character : Set of characters
	 */
	public void setCharacters(Set<PlayerCharacter> character);
	
	/**
	 * Add PlayerCharacter to the actual PlayerCharacters unlocked
	 * @param character : the new PlayerCharacter
	 */
	public void addCharacter(PlayerCharacter character);
	
	/**
	 * Delete a character from the actual PlayerCharacters unlocked
	 * @param character : the character to be deleted
	 */
	public void deleteCharacter(PlayerCharacter character);

}