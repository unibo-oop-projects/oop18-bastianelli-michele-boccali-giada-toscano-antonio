package model.factories;

import java.util.Random;
import java.util.Set;

import controller.entities.Platform;
import enumerators.PlatformSize;
import enumerators.PlatformType;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.PlatformModel;
import model.physics.BodyBuilderImpl;

public class FactoryPlatform {
	
	private final static Dimension2D DEFAULT_PLATFORM_DIMENSION = new Dimension2D(70, 20);
	private final static float DEFAULT_RESTITUTION = 1;
	
	private static final double PLATFORM_SPACING = 20.0;
	private static final double MAX_JUMP = 50.0;
	private static final Random RANDOM = new Random();
	private static PlatformModel topPlatform;
	
	public FactoryPlatform() {}
	
	public PlatformModel createPlatform(PlatformType type, Set<Platform> set , Dimension2D screenDimension, int step) {
		final Point2D position = calculatePlatformPosition(set, screenDimension, step);
		//final Point2D position = new Point2D(100, 100);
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
	
	
	private Point2D calculatePlatformPosition(Set<Platform> set, Dimension2D screenDimension, int step) {
		/*platform spacing is multiplied by 1,step.*/
		double spacing = PLATFORM_SPACING * (1 + ((double) step / 10));
		
		/*jumping should not be impossible, max spacing is set to maximum jump height - maximum platform height*/
		double maxPlatformSize = PlatformSize.BIG.getSize().getHeight();
		if (spacing > MAX_JUMP - maxPlatformSize) {
			spacing = MAX_JUMP - maxPlatformSize;
		}
		
		/* x + y must not be greater than the maximum jump*/
		/*get random y*/
		double rnd = RANDOM.nextDouble();
		
		double totalDistance = MAX_JUMP;
		
		double platformX = rnd * (screenDimension.getWidth() - PlatformSize.BIG.getSize().getWidth());
		
		totalDistance -= platformX;
		System.out.println(totalDistance);
		
		double platformY = topPlatform == null ? spacing : topPlatform.getPhysicPosition().getY() + spacing;
		
		System.out.println(platformX + " " + platformY);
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
