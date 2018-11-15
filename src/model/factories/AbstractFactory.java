package model.factories;

import java.util.concurrent.ConcurrentLinkedQueue;

import enumerators.EnemyCharacter;
import enumerators.PlatformType;
import enumerators.PlayerCharacter;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.EnemyModel;
import model.PlatformModel;
import model.PlayerModel;

public class AbstractFactory {
	
	private AbstractFactory() {}
	
	public static PlayerModel createPlayer(PlayerCharacter playerCharacter, Point2D position) {
		FactoryPlayer fPlayer = new FactoryPlayer();
		return fPlayer.createPlayer(playerCharacter, position);
	}
	
	public static EnemyModel createEnemy(EnemyCharacter enemyCharacter) {
		FactoryEnemy fEnemy = new FactoryEnemy();
		return fEnemy.createEnemy(enemyCharacter);
	}
	
	public static PlatformModel createPlatform(PlatformType platformType, ConcurrentLinkedQueue<PlatformModel> platformQueue, Dimension2D screenDimension, int step) {
		FactoryPlatform fPlatform = new FactoryPlatform();
		return fPlatform.createPlatform(platformType, platformQueue, screenDimension, step);
	}
	
}
