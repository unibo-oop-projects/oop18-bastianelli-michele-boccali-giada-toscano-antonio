package enumerators;

/**
 *	Contain all the enemies of the game. Enemies dimension will be used to calculate collisions and placing.
 */
public enum EnemyCharacter implements Type {
	GOOMBA(40, 60),
	FROSTY(40,60);
	
	private int width;
	private int height;
	
	private EnemyCharacter(int width, int height) {
		this.width = width;
		this.height = height;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}
}
