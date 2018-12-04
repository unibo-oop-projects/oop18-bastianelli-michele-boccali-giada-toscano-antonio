package controller;
import java.util.Iterator;
import java.util.Optional;

import common.CommonStrings;
import common.EventBusConnection;
import common.Log;
import common.events.MsgEvent;
import controller.entities.Entity;
import controller.entities.Platform;
import controller.menu.Controller;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.collections.ObservableList;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.Scene;
import model.GameModel;
import view.GameView;

/**
 * The game main controller.
 */
public final class GameController extends EventBusConnection implements Controller {

	private static final GameController INSTANCE = new GameController();
	private PlatformGenerator platformGenerator;
	private EnemyGenerator enemyGenerator;
	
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
	 * Initiates the controller.
	 * @param playerCharacter - current player Character
	 * @param optionalLevel - selected level
	 */
	public void init(final PlayerCharacter playerCharacter, Optional<Level> optionalLevel) {
		if (optionalLevel.isPresent()) {
			this.level = optionalLevel.get();
			

			view = new GameView(this);

			model = new GameModel(level);
			model.createPlayer(playerCharacter, new Point2D((CommonStrings.WINDOW_WIDTH/2), 300));

			platformGenerator = new PlatformGenerator(level);
			platformGenerator.initLevel();
			enemyGenerator = new EnemyGenerator(level);
			enemyGenerator.init();
		} else {
			throw new IllegalArgumentException("Null level exception");
		}
	}
	
	/**
	 * Starts the controller.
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

		model.updateWorld();

		//camera update
		view.getCamera().update();

		//tell all entities to update
		model.getEntities().stream().forEach(e -> e.updateEntity());
		//super.getBus().post(new UpdateEvent());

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
	 * Adds an entity to the collection.
	 * @param entity - entity to add
	 */
	public void addEntityToCollection(final Entity entity) {
		model.getEntities().add(entity);
	}
	
	/**
	 * Adds a platform to the platform collection.
	 * @param platform - platform to add
	 */
	public void addPlatformToCollection(final Platform platform) {
		model.getPlatformSet().add(platform);
	}
	
	/**
	 * Returns the current step.
	 * @return current step.
	 */
	public int getStep() {
		return step;
	}
	
	/**
	 * Returns the game model, that is all the entities and the world.
	 * @return game model
	 */
	@Deprecated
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
	
	public Dimension2D getViewDimension() {
		return view.getDimension();
	}

	/**
	 * Returns the children of the root of the scene
	 * @return the ObservableList of the root nodes.
	 */
	public ObservableList<Node> getViewNodes() {
		return view.getRootNodes();
	}

	@Override
	public void sendMsgEvent(MsgEvent event) {}
	
}

