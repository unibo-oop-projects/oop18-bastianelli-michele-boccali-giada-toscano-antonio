package factories;

import controller.entities.Enemy;
import controller.entities.Platform;
import controller.entities.Player;
import enumerators.EnemyCharacter;
import enumerators.PlatformType;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;

/**
 * Abstract Factory to create all entities by calling the appropriate method.
 */
public final class AbstractFactory {

	private AbstractFactory() {	}
	
	/**
	 * Create a Player.
	 * @param playerCharacter
	 * 			type of the player to create
	 * @param position
	 * 			where to create
	 * @return a {@link Player} entity
	 */
	public static Player createPlayer(final PlayerCharacter playerCharacter, final Point2D position) {
		final FactoryPlayer fPlayer = new FactoryPlayer();
		return (Player) fPlayer.createEntity(playerCharacter, position);
	}
	
	/**
	 * Create an Enemy.
	 * @param enemyCharacter
	 * 			type of the enemy to create
	 * @param position
	 * 			where to create
	 * @return a {@link Enemy} entity
	 */
	public static Enemy createEnemy(final EnemyCharacter enemyCharacter, final Point2D position) {
		final FactoryEnemy fEnemy = new FactoryEnemy();
		return (Enemy) fEnemy.createEntity(enemyCharacter, position);
	}
	
	/**
	 * Create a Platform.
	 * @param platformType
	 * 			type of the platform to create
	 * @param position
	 * 			where to create
	 * @return a {@link Platform} entity
	 */
	public static Platform createPlatform(final PlatformType platformType, final Point2D position) {
		final FactoryPlatform fPlatform = new FactoryPlatform();
		return (Platform) fPlatform.createEntity(platformType, position);
	}
	
}
