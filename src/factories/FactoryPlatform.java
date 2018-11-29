package model.factories;

import java.util.Random;
import java.util.Set;

import common.CommonStrings;
import common.Log;
import controller.entities.Platform;
import enumerators.PlatformType;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.PlatformModel;
import model.physics.BodyBuilderImpl;

public class FactoryPlatform {
	
	private final static Dimension2D DEFAULT_PLATFORM_DIMENSION = new Dimension2D(70, 20);
	private final static float DEFAULT_RESTITUTION = 1;
	
	private static final double PLATFORM_SPACING = 70.0;
	private static final double DELTA_HEIGHT = 250.0;
	private static final int DIFFICULTY_CHANGE_FACTOR = 100;
	private static final Random RANDOM = new Random();
	private static double topPlatformY = CommonStrings.WINDOW_HEIGHT;
	
	public FactoryPlatform() {}
	
	public PlatformModel createPlatform(PlatformType type, Set<Platform> set, int step) {
		final Point2D position = calculatePlatformPosition(set, step);
		switch (type) {
		case SMALL:
			return new SmallPlatform(position);
		case NORMAL:
			return new NormalPlatform(position);
		case BIG:
			return new BigPlatform(position);
		}
		//error
		return null;
	}
	
	
	private Point2D calculatePlatformPosition(Set<Platform> set, int step) {
		/*platform spacing is multiplied by 1,step.*/
		double spacing = PLATFORM_SPACING * (1 + ((double) step / DIFFICULTY_CHANGE_FACTOR));
		Log.add(spacing + "");
		/*jumping should not be impossible, max spacing is set to maximum jump height - maximum platform height*/
		if (spacing > DELTA_HEIGHT - PLATFORM_SPACING) {
			spacing = DELTA_HEIGHT - PLATFORM_SPACING;
		}
		
		/* x + y must not be greater than the maximum jump*/
		/*get random y*/
		double rnd = RANDOM.nextDouble();
		
		double totalDistance = DELTA_HEIGHT;
		
		double platformX = rnd * (CommonStrings.WINDOW_WIDTH - PLATFORM_SPACING);
		
		totalDistance -= platformX;
		
		double platformY;
		platformY = topPlatformY - spacing; 
		topPlatformY = platformY; 
		
		Log.add(platformX + " - " + platformY);
		return new Point2D(platformX, platformY);
	}
	
	private final class SmallPlatform extends PlatformModel {

		public SmallPlatform(Point2D position) {
			super(BodyBuilderImpl.getInstance()
					.size(DEFAULT_PLATFORM_DIMENSION)
					.position(position)
					.allowedToSleep(true)
					.moveable(false)
					.restitution(DEFAULT_RESTITUTION)
					.build());
			this.setImageName("brick.png");
		}
	}
	
	private final class NormalPlatform extends PlatformModel {

		public NormalPlatform(Point2D position) {
			super(BodyBuilderImpl.getInstance()
					.size(DEFAULT_PLATFORM_DIMENSION)
					.position(position)
					.allowedToSleep(true)
					.moveable(false)
					.restitution(DEFAULT_RESTITUTION)
					.build());
			this.setImageName("brick.png");
		}
	}
	
	private final class BigPlatform extends PlatformModel {

		public BigPlatform(Point2D position) {
			super(BodyBuilderImpl.getInstance()
					.size(DEFAULT_PLATFORM_DIMENSION)
					.position(position)
					.allowedToSleep(true)
					.moveable(false)
					.restitution(DEFAULT_RESTITUTION)
					.build());
			this.setImageName("brick.png");
		}
	}
}
