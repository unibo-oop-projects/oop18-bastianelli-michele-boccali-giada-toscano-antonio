package model.factories;


import enumerators.PlayerCharacter;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.PlayerModel;
import model.physics.BodyBuilderImpl;
import model.physics.Speed;

public final class FactoryPlayer {
	
	static final Dimension2D DEFAULT_DIMENSION = new Dimension2D(50, 70);
	static final  Speed DEFAULT_SPEED = new Speed(1, 0);
	
	public FactoryPlayer() {}
	
	public PlayerModel createPlayer(PlayerCharacter character, Point2D position) { 
		switch (character) {
		case BIRD:
			return new Bird(position);
		case TUX:
			return new Tux(position);
		}
		return null;
	}
	
	private class Bird extends PlayerModel {

		private final static String IMAGE = "bird.png";
		
		private Bird(Point2D position) {
			super(DEFAULT_SPEED, BodyBuilderImpl.getInstance()
					.position(position)
					.size(DEFAULT_DIMENSION)
					.build());
			this.setImageName(IMAGE);
		}
	}
	
	private final static class Tux extends PlayerModel {
		
		private final static float FRICTION = 0.5f;
		private final static float GRAVITY = 0.9f;
		private final static Speed SPEED = new Speed(2, 0);
		private final static String IMAGE = "tux.png";
		
		private Tux(Point2D position) {
			super(SPEED, BodyBuilderImpl.getInstance()
					.position(position)
					.size(DEFAULT_DIMENSION)
					.friction(FRICTION)
					.gravity(GRAVITY)
					.build());
			this.setImageName(IMAGE);
		}
	}
}
