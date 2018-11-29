package factories;

import java.util.Random;

import common.CommonStrings;
import controller.entities.Platform;
import enumerators.PlatformType;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import model.entities.PlatformModel;
import model.physics.BodyBuilderImpl;
import view.entities.EntityView;
import view.entities.EntityViewImpl;

public class FactoryPlatform {
	
	private final static Dimension2D DEFAULT_PLATFORM_DIMENSION = new Dimension2D(70, 20);
	private final static String IMAGE = "brick.png";
	private final static float DEFAULT_RESTITUTION = 1;
	
	private static final double PLATFORM_SPACING = 70.0;
	private static final double DELTA_HEIGHT = 250.0;
	private static final int DIFFICULTY_CHANGE_FACTOR = 100;
	private static final Random RANDOM = new Random();
	private static double topPlatformY = CommonStrings.WINDOW_HEIGHT;
	
	public FactoryPlatform() {}
	
	public Platform createPlatform(PlatformType type, Point2D position) {
		final PlatformModel model = createModel(type, position);
		final EntityView view = createView(model);
		return new Platform(model, view);
	}
	
	private PlatformModel createModel(PlatformType type, Point2D position) {
		switch (type) {
		case SIMPLE:
			return new SimplePlatform(position);
		case ANIMATE:
			return new AnimatePlatform(position);
		case ONEJUMP:
			return new OneJumpPlatform(position);
		default:
			generateError(type.toString());
		}
		return null;
	}
	
	private EntityView createView(EntityModel eModel) {
		final EntityView view = new EntityViewImpl(eModel);
		view.fitViewToDimension(true);
		return view;
	}
	
	private void generateError(String msg) {
		throw new IllegalArgumentException("Character not found: " + msg);
	}
	
	private final class SimplePlatform extends PlatformModel {

		public SimplePlatform(Point2D position) {
			super(BodyBuilderImpl.getInstance()
					.size(DEFAULT_PLATFORM_DIMENSION)
					.position(position)
					.allowedToSleep(true)
					.moveable(false)
					.restitution(DEFAULT_RESTITUTION)
					.build(), IMAGE);
		}
	}
	
	private final class AnimatePlatform extends PlatformModel {

		public AnimatePlatform(Point2D position) {
			super(BodyBuilderImpl.getInstance()
					.size(DEFAULT_PLATFORM_DIMENSION)
					.position(position)
					.allowedToSleep(true)
					.moveable(false)
					.restitution(DEFAULT_RESTITUTION)
					.build(), IMAGE);
		}
	}
	
	private final class OneJumpPlatform extends PlatformModel {

		public OneJumpPlatform(Point2D position) {
			super(BodyBuilderImpl.getInstance()
					.size(DEFAULT_PLATFORM_DIMENSION)
					.position(position)
					.allowedToSleep(true)
					.moveable(false)
					.restitution(DEFAULT_RESTITUTION)
					.build(), IMAGE);
		}
	}
}
