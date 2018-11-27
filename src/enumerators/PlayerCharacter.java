package enumerators;


/**
 * Enum containing the list of the player characters those can be chosen. 
 */
public enum PlayerCharacter {
	TUX("tux.png", 0),
	BIRD("bird.png", 1000);
	
	
	private String imageName;
	private int cost;

	PlayerCharacter(String imageName, int cost) {
		this.imageName = imageName;
		this.cost = cost;
	}
	
	public String getImageName() {
		return imageName;
	}

	public int getCost() {
		return cost;
	}

}


