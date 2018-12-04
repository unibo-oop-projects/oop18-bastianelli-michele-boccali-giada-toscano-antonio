package enumerators;

/**
 * Contain all the platform those can be found in the game.
 * A platform type has to contain at least its width and height
 */
public enum PlatformType implements Type {
	SIMPLE("brick.png", 70, 20),
	ANIMATE("brick.png", 70, 20),
	ONEJUMP("brick.png", 70, 20);
	
	private int width;
	private int height;
	private String imageName;

	private PlatformType(final String imageName, final int width, int height) {
		this.imageName = imageName;
		this.width = width;
		this.height = height;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	@Override
	public String getImageName() {
		return imageName;
	}
}