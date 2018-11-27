package model;

import java.util.Set;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.World;

import com.google.common.collect.Sets;

import controller.entities.Entity;
import controller.entities.Platform;
import controller.entities.Player;
import enumerators.Level;

public final class GameModel {
	
	private static final float TIME_STEP = 1.0f / 20.f;
	private static final int VELOCITY_ITERATION = 8;
	private static final int POSITION_ITERATIONS = 3;
	
	private World world;
	private Set<Platform> platformSet;
	private Set<Entity> entities;
	private Player player;
	
	private static final Vec2 GRAVITY = new Vec2(0, 9.8f);


	public GameModel(Level level) {
		world = new World(GRAVITY.mul((float) level.getDifficulty()));
		platformSet = Sets.newConcurrentHashSet();
		entities = Sets.newConcurrentHashSet();
	}
	
	public void updateModel() {
		world.step(TIME_STEP, VELOCITY_ITERATION, POSITION_ITERATIONS);
	}
	
	/**
	 * Returns the JBox2D world.
	 * @return the JBox2D world.
	 */
	public World getWorld() {
		return world;
	}

	public Set<Platform> getPlatformSet() {
		return platformSet;
	}

	public Set<Entity> getEntities() {
		return entities;
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}

}
