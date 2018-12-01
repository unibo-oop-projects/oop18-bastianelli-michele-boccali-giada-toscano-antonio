package factories;

import controller.entities.Enemy;
import enumerators.EnemyCharacter;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EnemyModel;
import model.entities.EntityModel;
import model.physics.BodyBuilderImpl;
import view.entities.EntityView;
import view.entities.EntityViewImpl;

@Deprecated
final class OLDFactoryEnemy {
	
	private final static float DEFAULT_ENEMY_GRAVITY = 0;
	private final static float DEFAULT_ENEMY_RESTITUTION = 0;

	public OLDFactoryEnemy() {}
	
	public Enemy createEnemy(EnemyCharacter character, Point2D position) {
		final EnemyModel model = createModel(character, position);
		final EntityView view = createView(model);
		return new Enemy(model, view);
	}
	
	private EnemyModel createModel(EnemyCharacter character, Point2D position) {
		switch (character) {
		case GOOMBA:
			return new Goomba(position);
		case FROSTY:
			return new Frosty(position);
		default:
			generateError(character.toString());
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
	
	/**
	 *	Goomba model class.
	 *	Specialization of the EnemyModel class
	 */
	private static class Goomba extends EnemyModel {
		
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
	private static class Frosty extends EnemyModel {
		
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
	

}
