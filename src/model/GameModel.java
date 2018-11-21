package model;

import java.util.HashSet;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.World;

import com.google.common.eventbus.EventBus;

import controller.Platform;

public final class GameModel {
	
	private static GameModel instance = null;
	
	private static World world;
	private static EventBus eventBus;
	
	private static HashSet<Platform> platformSet;
	
	private static final Vec2 GRAVITY = new Vec2(0, 9.8f);

	/**
	 * Empty constructor by singleton reference.
	 */
	private GameModel() {
		world = new World(GRAVITY);
		eventBus = new EventBus();
		platformSet = new HashSet<>();
		
	}
	
	public synchronized static GameModel getInstance() {
		if (instance == null) {
			instance = new GameModel();
		}
		return instance;
	}
	
	/**
	 * Returns the JBox2D world.
	 * @return the JBox2D world.
	 */
	public static World getWorld() {
		return world;
	}

	/**
	 * Returns the eventBus
	 * @return the eventBus.
	 */
	public static EventBus getEventBus() {
		return eventBus;
	}

	public static HashSet<Platform> getPlatformSet() {
		return platformSet;
	}

}
