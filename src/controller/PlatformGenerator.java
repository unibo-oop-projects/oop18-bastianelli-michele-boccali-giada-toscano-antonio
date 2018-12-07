package controller;

import java.util.Random;
import java.util.Set;

import org.jbox2d.common.Vec2;

import common.CommonStrings;
import common.Log;
import controller.entities.Platform;
import enumerators.Level;
import enumerators.PlatformType;
import factories.AbstractFactory;
import javafx.geometry.Point2D;
import utils.Box2DUtils;

/**
 * Generates platforms based on player height and difficulty level.
 */
public class PlatformGenerator {

	private static final int MAX_PLATFORMS = 20;
	private static final double PLATFORM_SPACING = 70.0;
	private static final double DELTA_HEIGHT = 250.0;
	private static final Random RANDOM = new Random();

	private PlatformType platformType = PlatformType.SIMPLE;
	private Platform topPlatform;
	private Level level;
	
	/**
	 * Generates platforms based on level.
	 * @param level to generate
	 */
	public PlatformGenerator(final Level level) {
		this.level = level;
	}
	
	/**
	 * Checks if new platforms are needed, and in that case it generates some. 
	 */
	public void update() {
		final Set<Platform> platforms = GameController.getInstance().getGameModel().getPlatformSet();
		while (platforms.size() < MAX_PLATFORMS) {
			final Point2D position = calculatePlatformPosition();
			topPlatform = AbstractFactory.createPlatform(platformType, Box2DUtils.pointToVec(position));
			GameController.getInstance().getGameModel().getPlatformSet().add(topPlatform);
			Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
		}
	}

	/**
	 * Generates the starting platforms.
	 */
	public void initLevel() {
		double fill = 0; 
		//stub platform to get height
		double platformHeight = AbstractFactory.createPlatform(platformType, new Vec2(CommonStrings.WINDOW_HEIGHT, CommonStrings.WINDOW_WIDTH)).getDimension().y;

		while (fill < CommonStrings.WINDOW_WIDTH) {
			//final Point2D position = new Point2D(fill, CommonStrings.WINDOW_HEIGHT - platformHeight);
			final Point2D position = new Point2D(fill, GameController.getInstance().getViewDimension().getHeight() - 55);
			Log.add(position.getX() + " " + position.getY());
			topPlatform = AbstractFactory.createPlatform(platformType, Box2DUtils.pointToVec(position));
			GameController.getInstance().addPlatformToCollection(topPlatform);
			GameController.getInstance().addEntityToCollection(topPlatform, topPlatform.getBody());
			Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
			fill += topPlatform.getDimension().x;
		}
		for (int i = 0; i < MAX_PLATFORMS; i++) {
			final Point2D position = calculatePlatformPosition();
			topPlatform = AbstractFactory.createPlatform(platformType, Box2DUtils.pointToVec(position));
			GameController.getInstance().getGameModel().getPlatformSet().add(topPlatform);
			GameController.getInstance().addEntityToCollection(topPlatform, topPlatform.getBody());
			Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
		}
	}

	/**
	 * Returns the highest platform in the scenary.
	 * @return platform
	 */
	public Platform getTopPlatform() {
		return topPlatform;
	}
	
	
	private Point2D calculatePlatformPosition() {

		final double maxHeight = GameController.getInstance().getMaxHeight();
		final double levelDifficulty = level.getDifficulty();

		final double heightFactor = (maxHeight * levelDifficulty) / GameController.getInstance().getVictoryHeight();

		double spacing = PLATFORM_SPACING * (1 + heightFactor);

		/*jumping should not be impossible, max spacing is set to maximum jump height - maximum platform height*/

		//temp
		if (spacing > DELTA_HEIGHT - PLATFORM_SPACING) {
			spacing = DELTA_HEIGHT - PLATFORM_SPACING;
		}

		/* x + y must not be greater than the maximum jump*/
		/*get random y*/
		final double rnd = RANDOM.nextDouble();

		final double platformX = rnd * (CommonStrings.WINDOW_WIDTH - PLATFORM_SPACING);

		final double platformY = topPlatform.getPhysicPosition().y - spacing; 

		final Point2D generatedPlatform = new Point2D(platformX, platformY);
		if (generatedPlatform.distance(Box2DUtils.vecToPoint(topPlatform.getPhysicPosition())) > DELTA_HEIGHT) {
			//TODO: check max distance
		} 
		return generatedPlatform;
	}
	
}
