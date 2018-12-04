package utils;

import controller.entities.Platform;
import javafx.geometry.Point2D;

/**
 *	Utility class used to help the creation of an entity.
 */
public final class EntityCreationUtils {
	
	private EntityCreationUtils() {}
	
	/**
	 * @param platform
	 * 			the platform on which place the entity
	 * @param entityWidth
	 * 				the entity physic width dimension
	 * @param entityHeight
	 * 				the entity physic height dimension
	 * @return the right position at the center of the platform where to place the entity
	 */
	public static Point2D getPositionOnPlatform(final Platform platform, final int entityWidth, final int entityHeight) {
		final double pWidth = platform.getDimension().getWidth() / 2;
		final double eWidth = entityWidth / 2;
		return platform.getPhysicPosition().add((pWidth - eWidth), -entityHeight);
	}
	
//	public static Point2D getPlatformPositionUnderEntity(final Entity entity, final Dimension2D platformDimension) {
//		return null;
//	}
//	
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
	public static double calculateSurfaceToWalkOn(final Platform platform) {
		return platform.getDimension().getWidth();
	}
}
