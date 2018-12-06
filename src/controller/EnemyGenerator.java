package controller;

import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.omg.CORBA.PUBLIC_MEMBER;

import com.google.common.collect.Iterators;

import common.CommonStrings;
import common.Log;
import controller.entities.Enemy;
import controller.entities.Entity;
import controller.entities.Platform;
import enumerators.EnemyCharacter;
import enumerators.Level;
import factories.AbstractFactory;
import javafx.geometry.Point2D;
import utils.EntityCreationUtils;

/**
 * Class that handles the enemy generation, based on difficulty.
 */
public class EnemyGenerator {

	private static final int MAX_ENEMIES = 2;
	private static final Random RANDOM = new Random();
	private Level level;
	private EnemyCharacter levelEnemy;
	
	/**
	 * Create an enemy generator.
	 * @param level - current level
	 */
	public EnemyGenerator(final Level level) {
		this.level = level;
		this.levelEnemy = EnemyCharacter.PARABEETLE;
	}
	
	/**
	 * Initializes the enemyGenerator and generates the first enemy.
	 */
	public void init() {
		final Set<Platform> platforms = GameController.getInstance().getGameModel().getPlatformSet();
		if (platforms.size() > 0) {
			this.generateEnemy(platforms);
		}
	}
	
	
	/**
	 * Does a tick of the enemy generator.
	 */
	public void update() {
		/*final Set<Enemy> enemies = GameController.getInstance().getGameModel().getEntities().stream()
				.filter(en -> en instanceof Enemy)
				.map(en -> (Enemy) en)
				.collect(Collectors.toSet());*/
		final Set<Platform> enemies = GameController.getInstance().getGameModel().getPlatformSet();
		while (enemies.size() < MAX_ENEMIES) {
			final Set<Platform> platforms = GameController.getInstance().getGameModel().getPlatformSet();
			generateEnemy(platforms);
		}

	}
	
	private void generateEnemy(final Set<Platform> platforms) {
		int rnd = RANDOM.nextInt(platforms.size());
		Iterator<Platform> iterator = platforms.iterator();
		Platform platform;
		do {
			platform = Iterators.get(iterator, rnd);
		} while (platform.getViewPosition().getY() < 0);
		final Point2D pos = EntityCreationUtils.getPositionOnPlatform(platform, levelEnemy.getWidth(), levelEnemy.getHeight());
		final Enemy enemy = AbstractFactory.createEnemy(levelEnemy, pos);
		GameController.getInstance().addEntityToCollection(enemy, enemy.getBody());
		Log.add("generated enemy on " + pos.getX() + "-" + pos.getY());
	}
}
