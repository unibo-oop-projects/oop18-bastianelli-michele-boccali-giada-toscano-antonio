package controller;
import java.util.Iterator;
import java.util.Optional;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.Body;

import com.google.common.eventbus.Subscribe;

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
import javafx.scene.Node;
import javafx.scene.Scene;
import model.CurrentUser;
import model.GameModel;
import model.UserDataInterface;
import view.GameView;
import view.PlayerInputManager;

/**
 * The game main controller
 */
public final class GameController extends EventBusConnection implements GameControllerInterface {
	
	private static final GameController INSTANCE = new GameController();

	private static final Vec2 PLAYER_POSITION = new Vec2(300, 300);
	private static final float FRAMERATE  = 1.0f / 60.0f;
	
	private PlatformGenerator platformGenerator;
	private EnemyGenerator enemyGenerator;
	private PlayerInputManager input;
	private HUD hud;
	private GameModel model;
	private GameView view;
	
	private int step;
	private int maxHeight = (int) Math.round(STARTING_Y);
	private Level level;

	private boolean victory;
	
	private static final double VICTORY_HEIGHT = 30000f;
	private static final double STARTING_X = 300.0;
	private static final double STARTING_Y = 300.0;
	
	private GameController() {
		super();
	}

	/**
	 * Returns the singleton instance of the GameController.
	 * @return instance
	 */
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
			final UserDataInterface data = CurrentUser.getInstance().getUser().getUserData();
			hud = new HUDImpl(data.getMaxHeight(), data.getCoin());
			input = new PlayerInputManager(view.getScene());
			platformGenerator = new PlatformGenerator(level);
			platformGenerator.initLevel();
			enemyGenerator = new EnemyGenerator(level);
			enemyGenerator.init();
			CollisionHandler collisionHandler = new CollisionHandler();
			victory = false;
		} else {
			throw new IllegalArgumentException("Null level exception");
		}
	}
	
	@Override
	public void start() {
		view.timerStart();
	}
	
	@Override
	public void stop() {
		model.stop();
		view.timerStop();
	}

	@Override
	public void tick() {
		step++;
		model.updateWorld();
		view.getCamera().update();
		model.updateEntities();
		platformGenerator.update();
		enemyGenerator.update();
		deletePassedEntities();
		checkDeath(model.getPlayer().getViewPosition().y);

		double currentPhyY = model.getPlayer().getPhysicPosition().y; 
		checkVictory(currentPhyY);

		if (Math.round(currentPhyY) > this.maxHeight) { 
			this.maxHeight = (int) Math.round(currentPhyY);
			hud.setMaxHeight(maxHeight);
		}
	}
	

	private void checkDeath(final double currentY) {
		if (currentY > CommonStrings.WINDOW_HEIGHT) {
			CurrentUser.getInstance().getUser().getUserData().setCoin(hud.getCoins());
			CurrentUser.getInstance().getUser().getUserData().setMaxHeight(hud.getMaxHeight());

			Log.add("Game over");
			sendMsgEvent(new MsgEvent(MsgStrings.END_GAME));
		}
	}
	
	private void checkVictory(final double currentY) {
		if (currentY >= VICTORY_HEIGHT) {
			if (!victory) {
				int unlockedLevel = CurrentUser.getInstance().getUser().getUserData().getLevel().ordinal();
				CurrentUser.getInstance().getUser().getUserData().setLevel(Level.values()[unlockedLevel + 1]);
				victory = true;
			}
		}
	}

	private void deletePassedEntities() {
		final Iterator<Platform> platformIterator = GameController.getInstance().getGameModel().getPlatformSet().iterator();
		while (platformIterator.hasNext()) {
			final Platform platform = platformIterator.next();
			if (platform.getViewPosition().y > (double) CommonStrings.WINDOW_HEIGHT) {
				Log.add("deleted platform, " + platform.getViewPosition().y + " > " + CommonStrings.WINDOW_HEIGHT);
				GameController.getInstance().getGameModel().getPlatformSet().remove(platform);
			}
		}
		/*
		final Iterator<Entity> entityIterator = GameController.getInstance().getGameModel().getEntities().iterator();
		while (entityIterator.hasNext()) {
			final Entity entity = entityIterator.next();
			if (entity.getViewPosition().getY() > (double) CommonStrings.WINDOW_HEIGHT) {
				Log.add("deleted enemy, " + entity.getViewPosition().getY()+ " > " + CommonStrings.WINDOW_HEIGHT);
				GameController.getInstance().getGameModel().getPlatformSet().remove(entity);
			}
		}
		*/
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
	
	/**
	 * Returns the max height the player has reached.
	 * @return max height
	 */
	public double getMaxHeight() {
		return maxHeight;
	}
	
	/**
	 * Returns the height the player has to reach to win.
	 * @return victory height
	 */
	public double getVictoryHeight() {
		return VICTORY_HEIGHT;
	}

	@Override
	@Subscribe
	public void sendMsgEvent(final MsgEvent event) {
		final String msg = event.getMsg();
		switch (msg) {
			case MsgStrings.END_GAME:
				getBus().post(new SceneEvent(SceneType.END_GAME));
				getBus().unregister(this);
				this.stop();
				FileUserManager.update(CurrentUser.getInstance().getUser());
				break;
			case MsgStrings.PAUSE:
				getBus().post(new SceneEvent(SceneType.GAME_MENU));
				getBus().unregister(this);
				this.stop();
				FileUserManager.update(CurrentUser.getInstance().getUser());
				break;
			default:
				break;				
		}
	}

}
