package model.physics;

import javafx.geometry.Point2D;

/**
 * Speed represents the characteristic speed of an entity to be applied when the entity has to intentionally move.
 */
public class Speed {

	private int valueX;
	private int valueY;

	/**
	 * @param valueX horizontal speed movement
	 * @param valueY vertical speed movement
	 */
	public Speed(int valueX, int valueY) {
		this.setValueX(valueX);
		this.setValueY(valueY);
	}
	
	/**
	 * 	Change the horizontal speed direction
	 * @return a new speed direction horizontally inverted
	 */
	public Speed changeDirectionX() {
		return new Speed(-getValueX(), getValueY());
	}
	
	/**
	 * Change the vertical speed direction
	 * @return a new speed direction vertically inverted
	 */
	public Speed changeDirectionY() {
		return new Speed(getValueX(), -getValueY());
	}

	/**
	 * @return the horizontal speed value
	 */
	protected int getValueX() {
		return valueX;
	}

	/**
	 * @return the vertical speed value
	 */
	protected int getValueY() {
		return valueY;
	}

	/**
	 * @param valueX
	 * 			the horizontal speed value
	 */
	public void setValueX(int valueX) {
		this.valueX = valueX;
	}

	/**
	 * @param valueY
	 * 			the vertical speed value
	 */
	public void setValueY(int valueY) {
		this.valueY = valueY;
	}
	
	/**
	 * @return convert the Speed into a Point2D
	 */
	public Point2D speedToPoint() {
		return new Point2D((double) valueX, (double) valueY);
	}
	
}
