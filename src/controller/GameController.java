package controller;

import org.jbox2d.dynamics.World;

import common.EventBusConnection;
import common.events.UpdateEvent;
import controller.entities.Player;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.LevelEntities;
import view.GameView;

public class GameController extends EventBusConnection {
	private final static GameController instance = new GameController();
	private static PlatformGenerator platformGenerator;
	
	private LevelEntities levelEntities;
	
	private Player player;

	private int step;
	private Level level = Level.LEVEL_1;
	
	private static final float TIME_STEP = 1.0f / 20.f;
	private static final int VELOCITY_ITERATION = 8;
	private static final int POSITION_ITERATIONS = 3;
	
	/**
	 * Empty constructor by singleton reference.
	 */
	private GameController() {
		super();
	}
	
	/**
	 * Returns the singleton instance and generates a new one if needed.
	 * @return singleton instance
	 */
	public static GameController getInstance() {
		return instance;
	}
	
	public void init(PlayerCharacter playerCharacter) {
		levelEntities = new LevelEntities();
		
		levelEntities.setPlayer(new Player(playerCharacter, new Point2D(300, 300)));
		
		platformGenerator = new PlatformGenerator(level);
		platformGenerator.initLevel();
		
	}
	
	public void start() {
		GameView.getInstance().timerStart();
	}
	
	public void stop() {
		GameView.getInstance().timerStop();
	}
	
	public void tick() {
		step++;
		
		//physics tick
		World world = levelEntities.getWorld();
		world.step(TIME_STEP, VELOCITY_ITERATION, POSITION_ITERATIONS);
		
		//camera update
		GameView.getInstance().getCamera().update();
		
		//tell all entities to update
		super.getBus().post(new UpdateEvent());
		
		platformGenerator.tick();
		
		//TODO: complete tick implementation
	}
	
	public int getStep() {
		return step;
	}
	
	public LevelEntities getLevelEntities() {
		return levelEntities;
	}

	public void setLevel(Level level) {
		this.level = level;
	}
	
}

