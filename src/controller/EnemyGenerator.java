package controller;

import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import org.jbox2d.common.Vec2;

import com.google.common.collect.Iterators;

import common.Log;
import controller.entities.Enemy;
import controller.entities.Platform;
import enumerators.EnemyCharacter;
import enumerators.Level;
import factories.AbstractFactory;
import utils.EntityCreationUtils;
import view.Camera;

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
     * 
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
        /*
         * final Set<Platform> platforms =
         * GameController.getInstance().getGameModel().getPlatformSet(); if
         * (platforms.size() > 0) { this.generateEnemy(); }
         */
    }

    /**
     * Does a tick of the enemy generator.
     */
    public void update() {
        final Set<Enemy> enemies = GameController.getInstance().getGameModel().getEnemiesSet();

        if (enemies.size() < MAX_ENEMIES) {
            generateEnemy();
            Log.add(enemies.size() + "");
        }

    }

    private void generateEnemy() {
        final Set<Platform> platforms = GameController.getInstance().getGameModel().getPlatformSet();
        if (platforms.size() > 0) {
            final Iterator<Platform> iterator = platforms.iterator();
            Platform platform = GameController.getInstance().getGameModel().getTopPlatform();
			final Vec2 pos = EntityCreationUtils.getPositionOnPlatform(platform, levelEnemy.getWidth(), levelEnemy.getHeight());
			final Enemy enemy = AbstractFactory.createEnemy(levelEnemy, pos);
			GameController.getInstance().getGameModel().addEntityToMap(enemy, enemy.getBody());
			Log.add("generated enemy on " + pos.x + "-" + pos.y);
        }
    }
}
