package model.factories;

import enumerators.EnemyCharacter;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.EnemyModel;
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
	
}
