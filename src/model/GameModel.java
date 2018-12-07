package model;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.Body;
import org.jbox2d.dynamics.World;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;

import controller.CollisionHandler;
import controller.entities.Enemy;
import controller.entities.Entity;
import controller.entities.Platform;
import controller.entities.Player;
import enumerators.Level;
import enumerators.PlayerCharacter;
import factories.AbstractFactory;

public final class GameModel {

	private static final int VELOCITY_ITERATION = 10;
	private static final int POSITION_ITERATIONS = 10;
	private float framerate;
	
	private World world;
	private Set<Platform> platformSet;
	private Map<Body, Entity> entitiesMap;
	private Player player;
	
	private static final Vec2 GRAVITY = new Vec2(0, 9.8f);

	/**
	 * Instantiates the game entities and the JBox2D world
	 * @param framerate
	 * @param level
	 */
	public GameModel(final float framerate, final Level level) {
		this.framerate = framerate;
		world = new World(GRAVITY.mul((float) level.getDifficulty()));
		world.setContactListener(new CollisionHandler());
		entitiesMap = Maps.newConcurrentMap();
	}
	
	/**
	 *	Does a JBox2D step and updates the model.
	 */
	public void updateWorld() {
		world.step(framerate, VELOCITY_ITERATION, POSITION_ITERATIONS);
	}
	
	public void updateEntities() {
		if (!entitiesMap.isEmpty()) {
			entitiesMap.values().stream().forEach(Entity::updateEntity);
		}
	}
	
	/**
	 * Returns the JBox2D world.
	 * @return the JBox2D world.
	 */
	public World getWorld() {
		return world;
	}
	
	/**
	 * Returns all spawned enemies.
	 * @return enemies set
	 */
	public Set<Enemy> getEnemiesSet(){
		return entitiesMap.values().stream()
		.filter(en -> en instanceof Enemy)
		.map(en -> (Enemy) en)
		.collect(Collectors.toSet());
	}
	
	/**
	 * Returns the set with platforms.
	 * @return the platform set
	 */
	public Set<Platform> getPlatformSet() {
		return entitiesMap.values().stream()
				.filter(pl -> pl instanceof Platform)
				.map(pl -> (Platform) pl)
				.collect(Collectors.toSet());
	}
	
	/**
	 * Returns all spawned entities.
	 * @return set with all entities
	 */
	public Set<Entity> getAllEntities(){
		return entitiesMap.values().stream()
				.filter(ent -> ent instanceof Entity)
				.map(ent -> (Entity) ent)
				.collect(Collectors.toSet());
	}
	

//	/**
//	 * Returns the set with all entities, except platforms.
//	 * @return the entities set
//	 */
//	public Set<Entity> getEntities() {
//		return entities;
//	}
//	
	
	public void stop() {
		entitiesMap.values().forEach(Entity::destroy);
		entitiesMap.clear();
		platformSet.clear();
	}
	
	public void removeEntityFromMap(final Entity entity) {
		if (!entitiesMap.isEmpty() && entitiesMap.containsKey(entity.getBody())) {
			entitiesMap.remove(entity.getBody());
		}
	}
	
	public void addEntityToMap(final Entity entity, final Body body) {
		entitiesMap.put(body, entity);
	}
	
	public Entity getEntityFromBody(final Body body) {
		if (!entitiesMap.isEmpty()) {
			if (entitiesMap.containsKey(body)) {
				return entitiesMap.get(body);
			}
			throw new IllegalArgumentException("This body doesn't exist inside the entity collection!");
		} else {
			throw new IllegalArgumentException("Entity collection is empty");
		}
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
	public void createPlayer(final PlayerCharacter character, final Vec2 position) {
		player = AbstractFactory.createPlayer(character, position);
		addEntityToMap(player, player.getBody());
	}

}
