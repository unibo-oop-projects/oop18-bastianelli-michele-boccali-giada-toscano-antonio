package controller;

import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import com.google.common.collect.Iterators;

import controller.entities.Enemy;
import controller.entities.Platform;
import enumerators.EnemyCharacter;
import enumerators.Level;
import factories.AbstractFactory;
import javafx.geometry.Point2D;
import utils.EntityCreationUtils;

public class EnemyGenerator {

	private static final int MAX_ENEMIES = 5;
	private static final Random RANDOM = new Random();
	private Level level;
	private EnemyCharacter levelEnemy;
	
	public EnemyGenerator(final Level level) {
		this.level = level;
		this.levelEnemy = EnemyCharacter.PARABEETLE;
	}
	
	public final void init() {
		final Set<Platform> platforms  = GameController.getInstance().getGameModel().getPlatformSet();
		if (!platforms.isEmpty() && platforms.size() > 0) {
			final int rnd = RANDOM.nextInt(platforms.size());
			final Iterator<Platform> iterator = platforms.iterator();
			final Platform platform = Iterators.get(iterator, rnd);
			final Point2D pos = EntityCreationUtils.getPositionOnPlatform(platform, levelEnemy.getWidth(), levelEnemy.getHeight());

			final Enemy enemy = AbstractFactory.createEnemy(levelEnemy, pos);
			GameController.getInstance().addEntityToCollection(enemy, enemy.getBody());

		}
	}
		
}
