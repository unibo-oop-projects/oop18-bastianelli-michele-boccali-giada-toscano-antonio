package factories;

import controller.entities.Enemy;
import controller.entities.Platform;
import controller.entities.Player;
import enumerators.EnemyCharacter;
import enumerators.PlatformType;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;

public final class AbstractFactory {
	
	private AbstractFactory() {}
	
	public static Player createPlayer(PlayerCharacter playerCharacter, Point2D position) {
		FactoryPlayer fPlayer = new FactoryPlayer();
		return fPlayer.createPlayer(playerCharacter, position);
	}
	
	public static Enemy createEnemy(EnemyCharacter enemyCharacter, Point2D position) {
		FactoryEnemy fEnemy = new FactoryEnemy();
		return (Enemy) fEnemy.createEntity(enemyCharacter, position);
	}
	
	public static Platform createPlatform(PlatformType platformType, Point2D position) {
		FactoryPlatform fPlatform = new FactoryPlatform();
		return fPlatform.createPlatform(platformType, position);
	}
	
}
