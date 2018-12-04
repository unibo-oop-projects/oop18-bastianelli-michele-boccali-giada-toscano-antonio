package factories;

import controller.entities.Entity;
import controller.entities.Platform;
import enumerators.PlatformType;
import enumerators.Type;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import model.entities.PlatformModel;
import model.physics.BodyBuilderImpl;
import view.entities.EntityView;

public class FactoryPlatform  extends GenericFactory {

	private final static Dimension2D DEFAULT_PLATFORM_DIMENSION = new Dimension2D(70, 20);
	private final static String IMAGE = "brick.png";
	private final static float DEFAULT_RESTITUTION = 1;
	
	public FactoryPlatform() {}
	
	@Override
	protected Entity createEntity(Type type, Point2D position) {
		final PlatformModel model = (PlatformModel) createModel(type, position);
		final EntityView view = createView(model);
		return new Platform(model, view);
	}
	
	@Override
	protected EntityModel createModel(Type type, Point2D position) {
		if(type instanceof PlatformType) {
			final PlatformType c  = PlatformType.class.cast(type);
			switch (c) {
			case SIMPLE:
				return new SimplePlatform(position);
			case ANIMATE:
				return new AnimatePlatform(position);
			case ONEJUMP:
				return new OneJumpPlatform(position);
			default:
				throwErrorBadCharacter(c.toString());
			}
		} else {
			throwErrorBadClass(type.getClass());
		}
		return null;
	}
	
	/**
	 *	Simple static platform
	 */
	private final class SimplePlatform extends PlatformModel {

		public SimplePlatform(Point2D position) {
			super(IMAGE, BodyBuilderImpl.getInstance()
							.size(DEFAULT_PLATFORM_DIMENSION)
							.position(position)
							.allowedToSleep(true)
							.moveable(false)
							.restitution(DEFAULT_RESTITUTION)
							.build());
		}
	}
	
	/**
	 *	A platform that can move
	 */
	private final class AnimatePlatform extends PlatformModel {

		public AnimatePlatform(Point2D position) {
			super(IMAGE, BodyBuilderImpl.getInstance()
							.size(DEFAULT_PLATFORM_DIMENSION)
							.position(position)
							.allowedToSleep(true)
							.moveable(false)
							.restitution(DEFAULT_RESTITUTION)
							.build());
		}
	}
	
	/**
	 *	A platform that will disappears after one jump
	 */
	private final class OneJumpPlatform extends PlatformModel {

		public OneJumpPlatform(Point2D position) {
			super(IMAGE, BodyBuilderImpl.getInstance()
							.size(DEFAULT_PLATFORM_DIMENSION)
							.position(position)
							.allowedToSleep(true)
							.moveable(false)
							.restitution(DEFAULT_RESTITUTION)
							.build());
		}
	}
	
}
