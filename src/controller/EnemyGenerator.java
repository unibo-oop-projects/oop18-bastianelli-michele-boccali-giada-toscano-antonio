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
import factories.EntityCreationUtils;
import javafx.geometry.Point2D;

public class EnemyGenerator {

	private static final int MAX_ENEMIES = 5;
	private static final Random RANDOM = new Random();
	private Level level;
	private EnemyCharacter levelEnemy;
	
	public EnemyGenerator(Level level) {
		this.level = level;
		levelEnemy = EnemyCharacter.GOOMBA;
	}
	
	public void init() {
		final Set platforms  = GameController.getInstance().getGameModel().getPlatformSet();
		if(platforms.size() > 0) {
			int rnd = RANDOM.nextInt(platforms.size());
			Iterator<Platform> iterator = platforms.iterator();
			final Platform platform = Iterators.get(iterator, rnd);
			final Point2D pos = EntityCreationUtils.getPositionOnPlatform(platform, levelEnemy.getWidth(), levelEnemy.getHeight());
			
			final Enemy enemy = AbstractFactory.createEnemy(levelEnemy, pos);
			GameController.getInstance().getGameModel().getEntities().add(enemy);
			
		}
	}
		
}
