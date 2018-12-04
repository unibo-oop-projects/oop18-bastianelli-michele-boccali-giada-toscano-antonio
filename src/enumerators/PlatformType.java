package enumerators;

/**
 * Contain all the platform those can be found in the game.
 * A platform type has to contain at least its width and height
 */
public enum PlatformType implements Type {
	SIMPLE(70, 20),
	ANIMATE(70, 20),
	ONEJUMP(70, 20);
	
	private int width;
	private int height;

	private PlatformType(int width, int height) {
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