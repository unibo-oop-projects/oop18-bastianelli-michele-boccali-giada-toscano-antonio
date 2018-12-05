package factories;

import common.Log;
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

	private static final float DEFAULT_RESTITUTION = 1.0f;
	
	@Override
	protected final Entity createEntity(final Type type, final Point2D position) {
		final PlatformModel model = (PlatformModel) createModel(type, position);
		Log.add("MODEL: " + model.getPhysicPosition().toString());
		final EntityView view = createView(model);
		Log.add("VIEW: " + view.getViewPosition().toString());
		return new Platform(model, view);
	}
	
	@Override
	protected final EntityModel createModel(final Type type, final Point2D position) {
		if (type instanceof PlatformType) {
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
	 *	Simple static platform.
	 */
	private static final class SimplePlatform extends PlatformModel {

		private static final PlatformType P_TYPE = PlatformType.SIMPLE;

		SimplePlatform(final Point2D position) {
			super(P_TYPE, BodyBuilderImpl.getInstance()
							.size(new Dimension2D(P_TYPE.getWidth(), P_TYPE.getHeight()))
							.position(position)
							.allowedToSleep(true)
							.friction(0)
							.moveable(false)
							.restitution(DEFAULT_RESTITUTION)
							.build());
		}
	}
	
	/**
	 *	A platform that can move.
	 */
	private static final class AnimatePlatform extends PlatformModel {

		private static final PlatformType P_TYPE = PlatformType.ANIMATE;

		AnimatePlatform(final Point2D position) {
			super(P_TYPE, BodyBuilderImpl.getInstance()
							.size(new Dimension2D(P_TYPE.getWidth(), P_TYPE.getHeight()))
							.position(position)
							.allowedToSleep(true)
							.moveable(false)
							.restitution(DEFAULT_RESTITUTION)
							.build());
		}
	}
	
	/**	
	 * A platform that will disappears after one jump.
	 */
	private static final class OneJumpPlatform extends PlatformModel {

		private static final PlatformType P_TYPE = PlatformType.ONEJUMP;

		OneJumpPlatform(final Point2D position) {
			super(P_TYPE, BodyBuilderImpl.getInstance()
							.size(new Dimension2D(P_TYPE.getWidth(), P_TYPE.getHeight()))
							.position(position)
							.allowedToSleep(true)
							.moveable(false)
							.restitution(DEFAULT_RESTITUTION)
							.build());
		}
	}
	
}
