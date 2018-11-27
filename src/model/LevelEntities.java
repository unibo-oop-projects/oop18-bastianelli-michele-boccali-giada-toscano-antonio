package model;

import java.util.HashSet;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.World;

import com.google.common.eventbus.EventBus;

import controller.entities.Entity;
import controller.entities.Platform;
import controller.entities.Player;

public final class LevelEntities {
	
	private World world;
	private HashSet<Platform> platformSet;
	private HashSet<Entity> entities;
	private Player player;
	
	private static final Vec2 GRAVITY = new Vec2(0, 9.8f);


	public LevelEntities() {
		world = new World(GRAVITY);
		platformSet = new HashSet<>();
		entities = new HashSet<>();
	}
	
	/**
	 * Returns the JBox2D world.
	 * @return the JBox2D world.
	 */
	public World getWorld() {
		return world;
	}

	public HashSet<Platform> getPlatformSet() {
		return platformSet;
	}

	public HashSet<Entity> getEntities() {
		return entities;
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}

}
