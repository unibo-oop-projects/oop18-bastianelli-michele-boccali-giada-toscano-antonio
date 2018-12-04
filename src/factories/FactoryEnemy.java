package factories;

import controller.entities.Enemy;
import controller.entities.Entity;
import enumerators.EnemyCharacter;
import enumerators.Type;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EnemyModel;
import model.entities.EntityModel;
import model.physics.BodyBuilderImpl;
import view.entities.EntityView;

public class FactoryEnemy extends GenericFactory {
	
	private final static float DEFAULT_ENEMY_GRAVITY = 0;
	private final static float DEFAULT_ENEMY_RESTITUTION = 0;
	
	@Override
	protected Entity createEntity(Type type, Point2D position) {
		final EnemyModel model = (EnemyModel) createModel(type, position);
		final EntityView view = createView(model);
		return new Enemy(model, view);
	}
	
	@Override
	protected EntityModel createModel(Type type, Point2D position) {
		if(type instanceof EnemyCharacter) {
			final EnemyCharacter c = EnemyCharacter.class.cast(type);
			switch (c) {
			case GOOMBA:
				return new Goomba(position);
			case FROSTY:
				return new Frosty(position);
			case BOMB:
				return new Bomb(position);
			case PARABEETLE:
				return new Parabeetle(position);
			default:
				throwErrorBadCharacter(c.toString());
			}
		} else {
			throwErrorBadClass(type.getClass());
		}
		return null;
	}
	
	/**
	 *	Goomba model class.
	 *	Specialization of the EnemyModel class
	 */
	private static final class Goomba extends EnemyModel {
		
		private final static EnemyCharacter E_TYPE = EnemyCharacter.GOOMBA;
		private final static String IMAGE = "goomba.png";
		
		private Goomba(Point2D position) {
			super(IMAGE, BodyBuilderImpl.getInstance()
							.position(position)
							.size(new Dimension2D(E_TYPE.getWidth(), E_TYPE.getHeight()))
							.gravity(DEFAULT_ENEMY_GRAVITY)
							.moveable(true)
							.solid(true)
							.build());
		}
	}
	
	/**
	 *	Frosty model class.
	 *	Specialization of the EnemyModel class
	 */
	private static final class Frosty extends EnemyModel {
		
		private final static EnemyCharacter E_TYPE = EnemyCharacter.FROSTY;
		private final static String IMAGE = "frosty.png";
		
		private Frosty(Point2D position) {
			super(IMAGE, BodyBuilderImpl.getInstance()
							.position(position)
							.size(new Dimension2D(E_TYPE.getWidth(), E_TYPE.getHeight()))
							.moveable(false)
							.solid(true)
							.restitution(DEFAULT_ENEMY_RESTITUTION)
							.gravity(DEFAULT_ENEMY_GRAVITY)
							.build());
		}
	}
	
	private static final class Bomb extends EnemyModel {
		
		private final static EnemyCharacter E_TYPE = EnemyCharacter.BOMB;
		private final static String IMAGE = "bomb.png";
		
		public Bomb(Point2D position) {
			super(IMAGE, BodyBuilderImpl.getInstance()
						.position(position)
						.size(new Dimension2D(E_TYPE.getWidth(), E_TYPE.getHeight()))
						.moveable(false)
						.solid(true)
						.restitution(DEFAULT_ENEMY_RESTITUTION)
						.gravity(DEFAULT_ENEMY_GRAVITY)
						.build());
			
		}
		
	}
	
	private static final class Parabeetle extends EnemyModel {

		private final static EnemyCharacter E_TYPE = EnemyCharacter.PARABEETLE;
		private final static String IMAGE = "parabeetle.png";
		
		public Parabeetle(Point2D position) {
			super(IMAGE, BodyBuilderImpl.getInstance()
						.position(position)
						.size(new Dimension2D(E_TYPE.getWidth(), E_TYPE.getHeight()))
						.moveable(false)
						.solid(true)
						.restitution(DEFAULT_ENEMY_RESTITUTION)
						.gravity(DEFAULT_ENEMY_GRAVITY)
						.build());
			
		}
		
	}
}
