package enumerators;


/**
 * Enum containing the list of the player characters those can be chosen. 
 */
public enum PlayerCharacter implements Type {
	TUX(50, 70, "tux.png", 0),
	BIRD(50, 70, "bird.png", 1000);
	
	
	private String imageName;
	private int cost;
	private int width;
	private int height;

	PlayerCharacter(int width, int height, String imageName, int cost) {
		this.width = width;
		this.height = height;
		this.imageName = imageName;
		this.cost = cost;
	}
	
	public String getImageName() {
		return imageName;
	}

	public int getCost() {
		return cost;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

}


