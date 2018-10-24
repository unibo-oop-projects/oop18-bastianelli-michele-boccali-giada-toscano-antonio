package enumerators;


/**
 * Enum containing the list of all the player characters those can be used. 
 * @author Chris
 */
public enum PlayerCharacter {
	BRICK ("brick.png", 10, 10, 400),
	BIRD ("bird.png", 10, 10, 400);
	
	private final String imgName;
	private final int movementY;
	private final int movementX;
	private final int maxJump;

	private PlayerCharacter(String imgName, int valueY, int valueX, int maxJump) {
		this.imgName = imgName;
		this.movementX = valueX;
		this.movementY = valueY;
		this.maxJump = maxJump;
	}

	public String getImgName() {
		return imgName;
	}

	public int getValueY() {
		return movementY;
	}

	public int getValueX() {
		return movementX;
	}

	public int getMaxJump() {
		return maxJump;
	}
}
