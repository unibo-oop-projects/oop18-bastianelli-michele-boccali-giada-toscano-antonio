package model.factories;

import java.util.HashSet;

import controller.GameController;
import controller.entities.Platform;
import enumerators.EnemyCharacter;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.entities.EnemyModel;
import model.physics.BodyBuilderImpl;

public final class FactoryEnemy {
	
	private final static Dimension2D DEFAULT_ENEMY_DIMENSION = new Dimension2D(50, 50);
	private final static float DEFAULT_ENEMY_GRAVITY = 0;
	private final static float DEFAULT_ENEMY_RESTITUTION = 0;
	
	public FactoryEnemy() {}
	
	public EnemyModel createEnemy(EnemyCharacter character) {
		int rand = (int) Math.random();
		Platform platform = getNthElement(GameController.getInstance().getLevelEntities().getPlatformSet(), 0);
		Point2D position = EntityCreationUtils.getPositionOnPlatform(platform, DEFAULT_ENEMY_DIMENSION);
		switch (character) {
		case GOOMBA:
			return new Goomba(position, EntityCreationUtils.calculateSurfaceToWalkOn(platform));
		case FROSTY:
			return new Frosty(position);
		default:
			generateError(character);
		}
		return null;
	}
	
	/*
	 * da spostare nella classe Utility
	 */
	private Platform getNthElement(HashSet<Platform> platformSet, int nth) {
		int x = 0;
		for (Platform p : platformSet) {
			if(x == nth) {
				return p;
			}
			x++;
		}
		return null;
	}
	
	private class Goomba extends EnemyModel {
		
		private final static String IMAGE = "goomba.png";
		
		private Goomba(Point2D position, double surfaceWidth) {
			super(BodyBuilderImpl.getInstance()
					.position(position)
					.size(DEFAULT_ENEMY_DIMENSION)
					.gravity(DEFAULT_ENEMY_GRAVITY)
					.moveable(true)
					.solid(true)
					.build());
			this.setImageName(IMAGE);
		}
	}
	
	private class Frosty extends EnemyModel {
		
		private final static String IMAGE = "frosty.png";
		
		private Frosty(Point2D position) {
			super(BodyBuilderImpl.getInstance()
					.position(position)
					.size(DEFAULT_ENEMY_DIMENSION)
					.moveable(false)
					.solid(true)
					.restitution(DEFAULT_ENEMY_RESTITUTION)
					.gravity(DEFAULT_ENEMY_GRAVITY)
					.build());
			this.setImageName(IMAGE);
		}
	}
	
	private void generateError(EnemyCharacter character) {
		throw new IllegalArgumentException("Invalid charcter: " + character.toString());
	}

}
