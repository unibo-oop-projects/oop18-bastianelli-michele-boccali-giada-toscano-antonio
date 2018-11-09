package controller;

import org.jbox2d.dynamics.World;

import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.EntityModel;
import model.FactoryPlayer;
import model.GameModel;
import view.Camera;
import view.GameView;

public class GameController {
	private static GameController instance = null;
	
	private static EntityModel player;
	
	private static final float timeStep = 1.0f / 60.f;
	private static final int velocityIterations = 6;
	private static final int positionIterations = 2;
	
	/**
	 * Empty constructor by singleton reference.
	 */
	private GameController() {
		//initialize model and view
		GameModel.getInstance();
		GameView.getInstance();
		
		//generate a player
		player = FactoryPlayer.getInstance().createPlayer(PlayerCharacter.BIRD, new Point2D(0, 0));
		
	}
	
	/**
	 * Returns the singleton instance and generates a new one if needed.
	 * @return singleton instance
	 */
	public synchronized static GameController getInstance() {
		if (instance == null) {
			instance = new GameController();
		}
		return new GameController();
	}
	
	public static void tick() {
		//get model instance
		GameModel.getInstance();
		
		//physics tick
		World world = GameModel.getWorld();
		world.step(timeStep, velocityIterations, positionIterations);
		
		//camera update
		GameView.getInstance().getCamera().update();
		
		//TODO: complete tick implementation
	}
	
	public static EntityModel getPlayer() {
		return player;
	}
	
}

