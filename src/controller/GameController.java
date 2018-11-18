package controller;

import org.jbox2d.dynamics.World;

import enumerators.Level;
import enumerators.PlatformType;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.EntityModel;
import model.GameModel;
import model.factories.AbstractFactory;
import view.GameView;

public class GameController {
	private static GameController instance = null;
	private static PlatformGenerator platformGenerator;
	
	private static Player player;

	private static int step;
	
	private static final float timeStep = 1.0f / 60.f;
	private static final int velocityIterations = 6;
	private static final int positionIterations = 2;
	
	/**
	 * Empty constructor by singleton reference.
	 */
	private GameController() {
		platformGenerator = new PlatformGenerator(Level.LEVEL_1);
		
		//generate a player
		player = new Player(PlayerCharacter.BIRD, new Point2D(300, 300));
		
	}
	
	/**
	 * Returns the singleton instance and generates a new one if needed.
	 * @return singleton instance
	 */
	public synchronized static GameController getInstance() {
		if (instance == null) {
			instance = new GameController();
		}
		return instance;
	}
	
	public static void tick() {
		step++;
		//get model instance
		GameModel.getInstance();
		
		//physics tick
		World world = GameModel.getWorld();
		world.step(timeStep, velocityIterations, positionIterations);
		
		GameView.getInstance();
		//camera update
		GameView.getCamera().update();
		
		
		platformGenerator.tick();
		
		//TODO: complete tick implementation
	}
	
	public static Player getPlayer() {
		return player;
	}
	
	public static int getStep() {
		return step;
	}
	
}

