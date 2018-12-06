package controller;
import java.util.Iterator;
import java.util.Optional;

import org.jbox2d.dynamics.Body;

import common.CommonStrings;
import common.EventBusConnection;
import common.Log;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import controller.entities.Entity;
import controller.entities.Platform;
import enumerators.Level;
import enumerators.PlayerCharacter;
import enumerators.SceneType;
import javafx.collections.ObservableList;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.Scene;
import model.GameModel;
import view.GameView;
import view.PlayerInputManager;

/**
 * The game main controller
 */
public final class GameController extends EventBusConnection implements GameControllerInterface {
	
	private static final GameController INSTANCE = new GameController();

	private static final Point2D PLAYER_POSITION = new Point2D(300, 300);
	private static final float FRAMERATE  = 1.0f / 60.0f;
	
	private PlatformGenerator platformGenerator;
	private EnemyGenerator enemyGenerator;
	private PlayerInputManager input;
	
	private GameModel model;
	private GameView view;
	
	private int step;
	private Level level;

	
	private GameController() {
		super();
	}

	public static GameController getInstance() {
		return INSTANCE;
	}

	@Override
	public void init(final PlayerCharacter playerCharacter, final Optional<Level> optionalLevel) {
		if (optionalLevel.isPresent()) {
			this.level = optionalLevel.get();
			view = new GameView(FRAMERATE, this);
			model = new GameModel(FRAMERATE, level);
			model.createPlayer(playerCharacter, PLAYER_POSITION);
			input = new PlayerInputManager(view.getScene());
			platformGenerator = new PlatformGenerator(level);
			platformGenerator.initLevel();
			enemyGenerator = new EnemyGenerator(level);
			//enemyGenerator.init();
			//CollisionHandler collisionHandler = new CollisionHandler();
		} else {
			throw new IllegalArgumentException("Level not valid");
		}
	}
	
	@Override
	public void start() {
		view.timerStart();
	}
	
	@Override
	public void stop() {
		view.timerStop();
	}

	@Override
	public void tick() {
		step++;
		model.updateWorld();
		//camera update
		view.getCamera().update();
		//tell all entities to update
		model.updateEntities();
		//super.getBus().post(new UpdateEvent());
		platformGenerator.update();
		//remove entities out of the screen
		deletePassedEntities();
		
		//TODO: complete tick implementation		
	}
	
	private void deletePassedEntities() {
		final Iterator<Platform> iterator = GameController.getInstance().getGameModel().getPlatformSet().iterator();
		while (iterator.hasNext()) {
			final Platform platform = iterator.next();
			if (platform.getViewPosition().getY() > (double) CommonStrings.WINDOW_WIDTH) {
				Log.add("deleted");
				GameController.getInstance().getGameModel().getPlatformSet().remove(platform);
			}
		}
	}
	
	@Override
	public void addEntityToCollection(final Entity entity, final Body body) {
		model.addEntityToMap(entity, body);
	}
	
	@Override
	public void addPlatformToCollection(final Platform platform) {
		model.getPlatformSet().add(platform);
	}
	
	@Override
	public int getStep() {
		return step;
	}
	
	@Override
	public GameModel getGameModel() {
		return model;
	}

	@Override
	public Level getLevel() {
		return level;
	}

	@Override
	public void setLevel(final Level level) {
		this.level = level;
	}

	@Override
	public Scene getScene() {
		return view.getScene();
	}
	
	@Override
	public Dimension2D getViewDimension() {
		return view.getDimension();
	}

	@Override
	public ObservableList<Node> getViewNodes() {
		return view.getRootNodes();
	}

	@Override
	public void sendMsgEvent(final MsgEvent event) {
		final String msg = event.getMsg();
		switch (msg) {
			case MsgStrings.END_GAME:
				getBus().post(new SceneEvent(SceneType.END_GAME));
				getBus().unregister(this);
				break;
			case MsgStrings.PAUSE:
				getBus().post(new SceneEvent(SceneType.GAME_MENU));
				getBus().unregister(this);
				break;
			default:
				break;
		}
	}
}
