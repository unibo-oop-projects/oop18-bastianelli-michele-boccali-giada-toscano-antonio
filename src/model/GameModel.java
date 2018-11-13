package model;

import java.util.HashSet;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.World;

import com.google.common.eventbus.EventBus;

import controller.Platform;

public class GameModel {
	
	private static GameModel instance = null;
	
	private static World world;
	private static EventBus eventBus;
	
	private static final Vec2 gravity = new Vec2(0, 9.8f);

	/**
	 * Empty constructor by singleton reference.
	 */
	private GameModel() {
		world = new World(gravity);
		eventBus = new EventBus();
		
		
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
		// TODO Auto-generated method stub
		return null;
	}

}
