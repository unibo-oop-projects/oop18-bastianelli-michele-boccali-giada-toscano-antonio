package model.factories;

import controller.entities.Entity;
import controller.entities.Platform;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;

/**
 *	Utility class used to help the creation of an entity
 */
public class EntityCreationUtils {
	
	/**
	 * @param platform
	 * 			the platform on which place the entity 
	 * @param entityDimension
	 * 			the entity physic dimension
	 * @return	the right position at the centre of the platform where to place the entity
	 */
	public static Point2D getPositionOnPlatform(Platform platform, Dimension2D entityDimension) {
		double pWidth = platform.getDimension().getWidth() / 2;
		double eWidth = entityDimension.getWidth() / 2;
		double eHeight = entityDimension.getHeight();
		return platform.getPhysicPosition().add((pWidth - eWidth), -eHeight);
	}
	
	public static Point2D getPlatformPositionUnderEntity(Entity entity, Dimension2D platformDimension) {
		return null;
	}
	
	/*
	 * work in progess
	 */
//	public static MovementArea calculateAreaToMoveIn(Platform platform, Dimension2D entityDimension) {
//		//top-left angle of the platform
//		Point2D startPos = platform.getPhysicPosition();
//		//top-right angle of the platform
//		Point2D finalPos = new Point2D(startPos.getX() + platform.getDimension().getWidth(), startPos.getY());
//		return new MovementArea(startPos, finalPos);
//	}
	
	/**
	 * @param platform
	 * 			the platform on which to place the enemy
	 * @return	the platform width where the enemy can walk on
	 */
	public static double calculateSurfaceToWalkOn(Platform platform) {
		return platform.getDimension().getWidth();
	}
}
