package model;

import java.io.Serializable;
import java.util.HashSet;

import enumerators.Level;
import enumerators.PlayerCharacter;

public class UserData implements Serializable{
	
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

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public double getScore() {
		return score;
	}

	public void setScore(double score) {
		this.score = score;
	}

	public HashSet<PlayerCharacter> getCharacters() {
		return characters;
	}

	public PlayerCharacter getCurrentCharacter() {
		return currentCharacter;
	}

	public void setCurrentCharacter(PlayerCharacter currentCharacter) {
		this.currentCharacter = currentCharacter;
	}

	public double getCoin() {
		return coin;
	}

	public void setCoin(double coin) {
		this.coin = coin;
	}

	public void setSprite(HashSet<PlayerCharacter> character) {
		this.characters = character;
	}
	
	public void addSprite(PlayerCharacter character) {
		this.characters.add(character);
	}
	
	public void deleteSprite(PlayerCharacter character) {
		this.characters.remove(character);
	}
	
	@Override
	public String toString() {
		return "level=" + level + ", score=" + score + ", coin=" + coin + ", sprites=" + characters;
	}
	
}
