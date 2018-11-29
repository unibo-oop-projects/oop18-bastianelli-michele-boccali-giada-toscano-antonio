package model;

import java.util.Set;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.World;

import com.google.common.collect.Sets;

import controller.entities.Entity;
import controller.entities.Platform;
import controller.entities.Player;
import enumerators.Level;
import enumerators.PlayerCharacter;
import factories.AbstractFactory;
import javafx.geometry.Point2D;

public final class GameModel {
	
	private static final float TIME_STEP = 1.0f / 20.f;
	private static final int VELOCITY_ITERATION = 8;
	private static final int POSITION_ITERATIONS = 3;
	
	private World world;
	private Set<Platform> platformSet;
	private Set<Entity> entities;
	private Player player;
	
	private static final Vec2 GRAVITY = new Vec2(0, 9.8f);

	/**
	 * Instantiates the game entities and the JBox2D world
	 * @param level
	 */
	public GameModel(Level level) {
		world = new World(GRAVITY.mul((float) level.getDifficulty()));
		platformSet = Sets.newConcurrentHashSet();
		entities = Sets.newConcurrentHashSet();
	}
	
	/**
	 *	Does a JBox2D step and updates the model.
	 */
	public void updateWorld() {
		world.step(TIME_STEP, VELOCITY_ITERATION, POSITION_ITERATIONS);
	}
	
	/**
	 * Returns the JBox2D world.
	 * @return the JBox2D world.
	 */
	public World getWorld() {
		return world;
	}
	
	/**
	 * Returns the set with platforms
	 * @return the platform set
	 */
	public Set<Platform> getPlatformSet() {
		return platformSet;
	}

	/**
	 * Returns the set with all entities, except platforms.
	 * @return the entities set
	 */
	public Set<Entity> getEntities() {
		return entities;
	}

	/**
	 * Returns the player entity.
	 * @return player entity.
	 */
	public Player getPlayer() {
		return player;
	}
	
	/**
	 * Create the player entity and put it into the entities set
	 * @param character
	 * 			the player character to create
	 * @param position
	 * 			the position where to create the player
	 */
	public void createPlayer(PlayerCharacter character, Point2D position) {
		player = AbstractFactory.createPlayer(character, position);
		entities.add(player);
	}

}
