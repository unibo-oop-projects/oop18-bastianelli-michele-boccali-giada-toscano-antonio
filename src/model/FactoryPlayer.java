package model;


import enumerators.EntityType;
import enumerators.PlayerCharacter;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.physics.BodyBuilderImpl;

public final class FactoryPlayer implements FactoryEntity {
	
	private final static FactoryPlayer FACTORY_PLAYER = new FactoryPlayer();
	private final Dimension2D defaultPlayerDimension = new Dimension2D(50, 70);
	
	private FactoryPlayer() {}

	public static FactoryPlayer getInstance() { 
		return FACTORY_PLAYER;
	}
	
	
	public EntityModel createPlayer(PlayerCharacter character, Point2D position) { 
		switch (character) {
		case BIRD:
			return new Bird(position);
		case TUX:
			return new Tux(position);
		}
		return null;
	}
	
	private class Bird extends EntityModel {

		public Bird(Point2D position) {
			super(EntityType.PLAYER, defaultPlayerDimension, 
					BodyBuilderImpl.getInstance()
					.position(position)
					.size(defaultPlayerDimension)
					.build());
			this.setImageName("bird.png");
		}
		
	}
	
	private class Tux extends EntityModel {

		public Tux(Point2D position) {
			super(EntityType.PLAYER, defaultPlayerDimension, 
					BodyBuilderImpl.getInstance()
					.position(position)
					.size(defaultPlayerDimension)
					.friction(0.5f)
					.build());
			this.setImageName("tux.png");
			this.setGravityScale(0.9);
		}
		
	}
}
