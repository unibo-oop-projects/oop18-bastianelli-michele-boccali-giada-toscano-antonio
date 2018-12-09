package controller;

import java.util.Iterator;
import java.util.Optional;

import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.Body;

import com.google.common.eventbus.Subscribe;

import common.EventBusConnection;
import common.Log;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import controller.entities.Entity;
import controller.entities.Platform;
import enumerators.EntityType;
import enumerators.Level;
import enumerators.PlayerCharacter;
import enumerators.SceneType;
import javafx.collections.ObservableList;
import javafx.geometry.Dimension2D;
import javafx.scene.Node;
import javafx.scene.Scene;
import model.CollisionHandler;
import model.CurrentUser;
import model.GameModel;
import model.UserDataInterface;
import view.Camera;
import view.GameView;
import view.PlayerInputManager;

/**
 * The game main controller
 */
public final class GameController extends EventBusConnection implements GameControllerInterface {

    private static final GameController INSTANCE = new GameController();

    private static final Vec2 PLAYER_POSITION = new Vec2(300, 300);
    private static final double STARTING_Y = 300f;
    private static final long FPS = 60;

    private static final double VICTORY_HEIGHT = 30000f;

    private PlatformGenerator platformGenerator;
    private EnemyGenerator enemyGenerator;
    private PlayerInputManager input;
    private HUD hud;
    private GameModel model;
    private GameView view;

    private int step;
    private int maxHeight = (int) -Math.round(STARTING_Y);

    private Level level;

    private boolean victory;
    private boolean gameOver;

    private GameController() {
        super();
    }

    /**
     * Returns the singleton instance of the GameController.
     * 
     * @return instance
     */
    public static GameController getInstance() {
        return INSTANCE;
    }

    @Override
    public void initNewGame(final PlayerCharacter playerCharacter, final Optional<Level> optionalLevel) {
        if (optionalLevel.isPresent()) {
            this.level = optionalLevel.get();
            view = new GameView(FPS, this);
            model = new GameModel(FPS, level);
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
            gameOver = false;
        } else {
            throw new IllegalArgumentException("Null level exception");
        }
    }

    @Override
    public void resumeGame() {
        view.timerStart();
        input.addListeners(view.getScene());
        this.registerOnBus();
    }

    @Override
    public void stopGame() {
        model.stop();
        view.timerStop();
        input.removeListeners(view.getScene());
    }

    /**
     * Pauses the game.
     */
    public void pauseGame() {
        view.timerStop();
        input.removeListeners(view.getScene());
    }

    @Override
    public void tick() {
        step++;
        model.updateWorld();
        view.getCamera().update();
        model.updateEntities();
        platformGenerator.update();
        enemyGenerator.update();

        double currentPhyY = model.getPlayer().getPhysicPosition().y;
        checkVictory(currentPhyY);

        if (Math.round(currentPhyY) > this.maxHeight) {
            this.maxHeight = (int) -Math.round(currentPhyY);
            hud.setMaxHeight(maxHeight);
        }

        checkEntitiesToDelete();
        model.deleteEntities();

        if (gameOver) {
            gameOver();
        }
    }

    private void gameOver() {
        CurrentUser.getInstance().getUser().getUserData().setCoin(hud.getCoins());
        CurrentUser.getInstance().getUser().getUserData().setMaxHeight(hud.getMaxHeight());

        Log.add("Game over");
        sendMsgEvent(new MsgEvent(MsgStrings.END_GAME));
    }

    private void checkVictory(final double currentY) {
        if (currentY >= VICTORY_HEIGHT) {
            if (!victory) {
                int unlockedLevel = CurrentUser.getInstance().getUser().getUserData().getLevel().ordinal();
                try {
                    CurrentUser.getInstance().getUser().getUserData().setLevel(Level.values()[unlockedLevel + 1]);
                } catch (ArrayIndexOutOfBoundsException ex) {
                    Log.add("All levels are unlocked");
                }
                victory = true;
            }
        }
    }

    /**
     * Adds entities to be deleted to the deleting map.
     */
    private void checkEntitiesToDelete() {
        final Iterator<Entity> entitiesIterator = GameController.getInstance().getGameModel().getAllEntities()
                .iterator();
        while (entitiesIterator.hasNext()) {
            final Entity entity = entitiesIterator.next();
            if (Camera.isYPastPlayer(entity.getPhysicPosition().y)) {
                model.removeEntityFromMap(entity);
                Log.add("removing entity");
                if (entity.getEntityType().equals(EntityType.PLAYER)) {
                    gameOver = true;
                }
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

    /**
     * Returns the max height the player has reached.
     * 
     * @return max height
     */
    public double getMaxHeight() {
        return maxHeight;
    }

    /**
     * Returns the height the player has to reach to win.
     * 
     * @return victory height
     */
    public double getVictoryHeight() {
        return VICTORY_HEIGHT;
    }

    @Override
    public void sendMsgEvent(final MsgEvent event) {
        final String msg = event.getMsg();
        switch (msg) {
        case MsgStrings.END_GAME:
            getBus().post(new SceneEvent(SceneType.END_GAME));
            getBus().unregister(this);
            this.pauseGame();
            FileUserManager.update(CurrentUser.getInstance().getUser());
            break;
        case MsgStrings.PAUSE:
            getBus().post(new SceneEvent(SceneType.GAME_MENU));
            getBus().unregister(this);
            this.pauseGame();
            FileUserManager.update(CurrentUser.getInstance().getUser());
            break;
        default:
            break;
        }
    }

}
