package controller;
import java.util.Iterator;
import java.util.stream.Stream;

import common.CommonStrings;
/**
 * The game main controller
 */
import common.EventBusConnection;
import common.Log;
import common.events.UpdateEvent;
import controller.entities.Platform;
import controller.entities.Player;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.collections.ObservableList;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import model.GameModel;
import view.GameView;

public class GameController extends EventBusConnection {
	private final static GameController INSTANCE = new GameController();
	private static PlatformGenerator platformGenerator;
	
	private GameModel model;
	private GameView view;
	
	private int step;
	private Level level;
	
	/**
	 * Private constructor by singleton reference.
	 */
	private GameController() {
		super();
	}
	
	/**
	 * Returns the singleton instance. GameController must be initiated first.
	 * @return singleton instance
	 */
	public final static GameController getInstance() {
		return INSTANCE;
	}
	
	/**
	 * Initiates the controller
	 * @param current player Character
	 * @param selected level
	 */
	public void init(PlayerCharacter playerCharacter, Level selectedLevel) {
		this.level = selectedLevel;
		
		view = new GameView();
		
		model = new GameModel(level);
		model.setPlayer(new Player(playerCharacter, new Point2D(300, 300)));

		platformGenerator = new PlatformGenerator(level);
		platformGenerator.initLevel();
		
	}
	
	/**
	 * Starts the controller
	 */
	public void start() {
		view.timerStart();
	}
	
	/**
	 * Stops the controller.
	 */
	public void stop() {
		view.timerStop();
	}
	
	/**
	 * Does a game tick, updates model, platform generator, and manages events.
	 */
	public void tick() {
		step++;
		
		model.updateModel();
		
		//camera update
		view.getCamera().update();
		
		//tell all entities to update
		super.getBus().post(new UpdateEvent());
		
		platformGenerator.update();
		
		//remove entities out of the screen
		deletePassedEntities();
		
		//TODO: complete tick implementation		
	}
	
	private void deletePassedEntities() {
		Iterator<Platform> iterator = GameController.getInstance().getGameModel().getPlatformSet().iterator();
		while (iterator.hasNext()) {
			Platform platform = iterator.next();
			if (platform.getViewPosition().getY() > (double) CommonStrings.WINDOW_WIDTH) {
				Log.add("deleted");
				GameController.getInstance().getGameModel().getPlatformSet().remove(platform);
			}
		}
	}
	
	/**
	 * Returns the current step
	 * @return current step.
	 */
	public int getStep() {
		return step;
	}
	
	/**
	 * Returns the game model, that is all the entities and the world.
	 * @return game model
	 */
	public GameModel getGameModel() {
		return model;
	}

	/**
	 * Returns the actual level
	 * @return the actual level
	 */
	public Level getLevel() {
		return level;
	}

	/**
	 * Sets the level
	 * @param level
	 */
	public void setLevel(Level level) {
		this.level = level;
	}

	/**
	 * Returns the game scene.
	 * @return the game scene
	 */
	public Scene getScene() {
		return view.getScene();
	}

	/**
	 * Returns the children of the root of the scene
	 * @return the ObservableList of the root nodes.
	 */
	public ObservableList<Node> getViewNodes() {
		return view.getRootNodes();
	}
	
}

