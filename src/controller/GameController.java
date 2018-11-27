package controller;

import common.EventBusConnection;
import common.events.UpdateEvent;
import controller.entities.Player;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.geometry.Point2D;
import model.GameModel;
import view.GameView;

public class GameController extends EventBusConnection {
	private final static GameController instance = new GameController();
	private static PlatformGenerator platformGenerator;
	
	private GameModel model;
	
	private int step;
	private Level level;
	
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
	
	public void init(PlayerCharacter playerCharacter, Level selectedLevel) {
		this.level = selectedLevel;
		
		model = new GameModel(level);
		model.setPlayer(new Player(playerCharacter, new Point2D(300, 300)));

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
		
		model.updateModel();
		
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
	
	public GameModel getGameModel() {
		return model;
	}

	public Level getLevel() {
		return level;
	}

	public void setLevel(Level level) {
		this.level = level;
	}
	
}

