package factories;


import controller.entities.Player;
import enumerators.PlayerCharacter;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.PlayerModel;
import model.physics.BodyBuilderImpl;
import model.physics.Speed;
import view.entities.EntityView;
import view.entities.EntityViewImpl;

@Deprecated
final class OLDFactoryPlayer {
	
	static final Dimension2D DEFAULT_DIMENSION = new Dimension2D(50, 70);
	static final  Speed DEFAULT_SPEED = new Speed(1, 0);
	
	public OLDFactoryPlayer() {}
	
	public Player createPlayer(PlayerCharacter character, Point2D position) { 
		final PlayerModel model = createModel(character, position);
		final EntityView view = createView(model);
		return new Player(model, view);
	}
	
	private PlayerModel createModel(PlayerCharacter character, Point2D position) {
		switch (character) {
		case BIRD:
			return new Bird(position);
		case TUX:
			return new Tux(position);
		default:
			generateError(character.toString());
		}
		return null;
	}
	
	private EntityView createView(PlayerModel eModel) {
		final EntityView view = new EntityViewImpl(eModel);
		view.fitViewToDimension(true);
		return view;
	}
	
	private void generateError(String msg) {
		throw new IllegalArgumentException("Character not found: " + msg);
	}
	
	private class Bird extends PlayerModel {

		private final static String IMAGE = "bird.png";
		
		private Bird(Point2D position) {
			super(IMAGE, DEFAULT_SPEED, BodyBuilderImpl.getInstance()
							.position(position)
							.size(DEFAULT_DIMENSION)
							.build());
		}
	}
	
	private final static class Tux extends PlayerModel {
		
		private final static float FRICTION = 0.5f;
		private final static float GRAVITY = 0.9f;
		private final static Speed SPEED = new Speed(2, 0);
		private final static String IMAGE = "tux.png";
		
		private Tux(Point2D position) {
			super(IMAGE, SPEED, BodyBuilderImpl.getInstance()
							.position(position)
							.size(DEFAULT_DIMENSION)
							.friction(FRICTION)
							.gravity(GRAVITY)
							.build());
		}
	}
}
