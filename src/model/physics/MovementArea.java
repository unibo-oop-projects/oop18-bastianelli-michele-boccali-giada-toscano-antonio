package model.physics;

import javafx.geometry.Point2D;

/**
 *	Represents the allowed area, of a rectangular shape, where the autonomous bot entity are allowed to move in.
 */
@Deprecated
public class MovementArea {

	private Point2D startingPosition;
	private Point2D finalPosition;

	/**
	 * @param startingPosition
	 * 			is the Point2D of the starting position
	 * @param finalPosition
	 * 			is the Point2D of the final position
	 */
	public MovementArea(Point2D startingPosition, Point2D finalPosition) {
		this.startingPosition = startingPosition;
		this.finalPosition = finalPosition;
	}
	
	/**
	 * @return the final position of the area
	 */
	public Point2D getFinalPosition() {
		return finalPosition;
	}

//	protected void setFinalPosition(Point2D finalPosition) {
//		this.finalPosition = finalPosition;
//	}
	
	/**
	 * @return the starting position of the area
	 */
	public Point2D getStartingPosition() {
		return startingPosition;
	}

//	protected void setStartingPosition(Point2D startingPosition) {
//		this.startingPosition = startingPosition;
//	}
}
