package model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import enumerators.Level;
import enumerators.PlayerCharacter;

/**
 * User's data that need to be reminded. 
 */

public class UserData implements Serializable, UserDataInterface {
	
	private static final transient long serialVersionUID = -884046000480293330L;
	
	private int level;
	private double score;
	private double coin;
	private HashSet<PlayerCharacter> characters;
	private PlayerCharacter currentCharacter;
	
	public UserData() {
		this.level = Level.LEVEL_1.ordinal();
		this.score = 0;
		this.coin = 0;
		this.characters = new HashSet<PlayerCharacter>();
		characters.add(PlayerCharacter.BIRD);
		currentCharacter = PlayerCharacter.BIRD;
	}

	@Override
	public int getLevel() {
		return level;
	}

	@Override
	public void setLevel(int level) {
		this.level = level;
	}

	@Override
	public double getScore() {
		return score;
	}

	@Override
	public void setScore(double score) {
		this.score = score;
	}

	@Override
	public HashSet<PlayerCharacter> getCharacters() {
		return characters;
	}

	@Override
	public PlayerCharacter getCurrentCharacter() {
		return currentCharacter;
	}

	@Override
	public void setCurrentCharacter(PlayerCharacter currentCharacter) {
		this.currentCharacter = currentCharacter;
	}

	@Override
	public double getCoin() {
		return coin;
	}

	@Override
	public void setCoin(double coin) {
		this.coin = coin;
	}

	@Override
	public void addCoin(double coin) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setCharacters(Set<PlayerCharacter> character) {
		this.characters = new HashSet<>(character);
	}

	@Override
	public void addCharacter(PlayerCharacter character) {
		this.characters.add(character);
	}

	@Override
	public void deleteCharacter(PlayerCharacter character) {
		this.characters.remove(character);
	}
	
	@Override
	public String toString() {
		return "level=" + level + ", score=" + score + ", coin=" + coin + ", sprites=" + characters;
	}
	
}
