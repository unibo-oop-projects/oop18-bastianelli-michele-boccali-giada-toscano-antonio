package factories;

import controller.entities.Entity;
import controller.entities.Player;
import enumerators.PlayerCharacter;
import enumerators.Type;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import model.entities.PlayerModel;
import model.physics.BodyBuilderImpl;
import model.physics.Speed;
import view.entities.EntityView;

public class FactoryPlayer extends GenericFactory {
	
	@Override
	protected final Entity createEntity(final Type type, final Point2D position) {
		final PlayerModel model = (PlayerModel) createModel(type, position);
		final EntityView view = createView(model);
		return new Player(model, view);
	}

	@Override
	protected final EntityModel createModel(final Type type, final Point2D position) {
		if (type instanceof PlayerCharacter) {
			final PlayerCharacter c = PlayerCharacter.class.cast(type);
			switch (c) {
			case BIRD:
				return new Bird(position);
			case TUX:
				return new Tux(position);
			default:
				throwErrorBadCharacter(c.toString());
			}
		} else {
			throwErrorBadClass(type.getClass());
		}
		return null;
	}
	
	private static final class Bird extends PlayerModel {
		private static final PlayerCharacter TYPE = PlayerCharacter.BIRD;

		private Bird(final Point2D position) {
			super(TYPE.getImageName(), 
					BodyBuilderImpl.getInstance()
							.position(position)
							.size(new Dimension2D(TYPE.getWidth(), TYPE.getHeight()))
							.build()); 
		}
	}
	
	private static final class Tux extends PlayerModel {
		private static final PlayerCharacter TYPE = PlayerCharacter.TUX;
		
		private static final float FRICTION = 0.5f;
		private static final float GRAVITY = 0.9f;
		private static final Speed SPEED = new Speed(2, 0);
		
		private Tux(final Point2D position) {
			super(TYPE.getImageName(), SPEED, 
					BodyBuilderImpl.getInstance()
							.position(position)
							.size(new Dimension2D(TYPE.getWidth(), TYPE.getHeight()))
							.friction(FRICTION)
							.gravity(GRAVITY)
							.build());
		}
	}

}
