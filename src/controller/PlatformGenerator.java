package controller;

import java.util.Random;

import javax.swing.Box.Filler;
import javax.swing.text.Position;

import common.CommonStrings;
import common.Log;
import controller.entities.Platform;
import enumerators.Level;
import enumerators.PlatformType;
import factories.AbstractFactory;
import javafx.geometry.Point2D;
import javafx.stage.Window;

/**
 * Generates platforms based on player height and difficulty level
 */
public class PlatformGenerator {
	
	private static final double GENERATION_THRESHOLD = 200.0;
	private static final int MAX_PLATFORMS = 10;
	private static final double PLATFORM_SPACING = 70.0;
	private static final double DELTA_HEIGHT = 250.0;
	private static final int DIFFICULTY_CHANGE_FACTOR = 100;
	private static final Random RANDOM = new Random();
	private static double topPlatformY = CommonStrings.WINDOW_HEIGHT;
	
	private PlatformType platformType = PlatformType.SIMPLE;
	private Platform topPlatform;
	private Level level;
	
	/**
	 * Generates platforms based on level
	 * @param level to generate
	 */
	public PlatformGenerator(Level level) {
		this.level = level;
	}
	
	/**
	 * Checks if new platforms are needed, and in that case it generates some. 
	 */
	public void update() {
//		//check if new platforms are needed
//		if (GameController.getInstance().getGameModel().getPlatformSet().size() < MAX_PLATFORMS) {
//			topPlatform = new Platform(PlatformType.NORMAL);
//		GameController.getInstance().getGameModel().getPlatformSet().add(topPlatform);
//		Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
//
//		}
	}

	/**
	 * Generates the starting platforms.
	 */
	public void initLevel() {
			double fill = 0; 
			//stub platform to get height
			double platformHeight = AbstractFactory.createPlatform(platformType, new Point2D(CommonStrings.WINDOW_HEIGHT, CommonStrings.WINDOW_WIDTH)).getDimension().getHeight();

			while (fill < CommonStrings.WINDOW_WIDTH) {
				//final Point2D position = new Point2D(fill, CommonStrings.WINDOW_HEIGHT - platformHeight);
				final Point2D position = new Point2D(fill, GameController.getInstance().getViewDimension().getHeight() - 55);
				Log.add(position.getX() + " " + position.getY());
				topPlatform = AbstractFactory.createPlatform(platformType, position);
				GameController.getInstance().addPlatformToCollection(topPlatform);
				Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
				fill += topPlatform.getDimension().getWidth();
			}
			for (int i = 0; i < MAX_PLATFORMS; i++) {
				final Point2D position = calculatePlatformPosition();
				topPlatform = AbstractFactory.createPlatform(platformType, position);
				GameController.getInstance().getGameModel().getPlatformSet().add(topPlatform);
				Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
			}
	}

	/**
	 * Returns the highest platform in the scenary
	 * @return platform
	 */
	public Platform getTopPlatform() {
		return topPlatform;
	}
	
	
	private Point2D calculatePlatformPosition() {
		/*platform spacing is multiplied by 1,step.*/
		final int step = GameController.getInstance().getStep();
		final int maxHeight = GameController.getInstance().getMaxHeight();
		Log.add(GameController.getInstance().getMaxHeight() + "");
		double spacing = PLATFORM_SPACING * (1 + ((double) maxHeight / DIFFICULTY_CHANGE_FACTOR));
		Log.add("Spacing: " + spacing);
		/*jumping should not be impossible, max spacing is set to maximum jump height - maximum platform height*/
		if (spacing > DELTA_HEIGHT - PLATFORM_SPACING) {
			spacing = DELTA_HEIGHT - PLATFORM_SPACING;
		}
		
		/* x + y must not be greater than the maximum jump*/
		/*get random y*/
		final double rnd = RANDOM.nextDouble();
		
		double totalDistance = DELTA_HEIGHT;
		
		final double platformX = rnd * (CommonStrings.WINDOW_WIDTH - PLATFORM_SPACING);
		
		totalDistance -= platformX;
		
		final double platformY;
		platformY = topPlatformY - spacing; 
		topPlatformY = platformY; 
		
		return new Point2D(platformX, platformY);
	}
	
}
