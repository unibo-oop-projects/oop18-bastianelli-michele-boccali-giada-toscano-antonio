package enumerators;

import javafx.geometry.Dimension2D;

/**
 * Platform sizes
 * @return a platform size
 */
public enum PlatformSize {
	SMALL (30, 20),
	NORMAL (50, 20),
	BIG (100, 20);
	
	private final double w;
	private final double h;
	
	/**
	 * Creates a new platform size.
	 * @param w
	 * 		Platform width
	 * @param h
	 * 		Platform height
	 */
	private PlatformSize(double w, double h) {
		this.w = w;
		this.h = h;
	}
	
	public Dimension2D getSize() {
		return new Dimension2D(w, h);
	}
}
