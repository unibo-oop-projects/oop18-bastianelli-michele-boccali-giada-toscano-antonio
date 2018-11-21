package controller;

import org.jbox2d.dynamics.World;

import common.UpdateEvent;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.GameModel;
import view.GameView;

public final class GameController {
	private static GameController instance = null;
	private static PlatformGenerator platformGenerator;
	
	private static Player player;

	private static int step;
	
	private static final float TIME_STEP = 1.0f / 60.f;
	private static final int VELOCITY_ITERATION = 6;
	private static final int POSITION_ITERATIONS = 2;
	
	/**
	 * Empty constructor by singleton reference.
	 */
	private GameController() {
		platformGenerator = new PlatformGenerator(Level.LEVEL_1);
		platformGenerator.init();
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
		//GameModel.getInstance();
		
		//physics tick
		World world = GameModel.getWorld();
		world.step(TIME_STEP, VELOCITY_ITERATION, POSITION_ITERATIONS);
		
		//camera update
		GameView.getCamera().update();
		
		//tell all entities to update
		GameModel.getEventBus().post(new UpdateEvent());
		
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

