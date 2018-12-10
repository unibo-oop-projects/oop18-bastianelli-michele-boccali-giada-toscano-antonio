package controller;

import java.util.Optional;

import org.jbox2d.common.Vec2;

import com.google.common.eventbus.Subscribe;

import common.CommonStrings;
import common.EventBusConnection;
import common.Log;
import common.MsgStrings;
import common.events.CoinEvent;
import common.events.EscEvent;
import common.events.SceneEvent;
import controller.entities.Coin;
import enumerators.CoinType;
import enumerators.Level;
import enumerators.PlayerCharacter;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.CurrentUser;
import model.GameModel;
import model.UserDataInterface;
import view.GameView;
import view.PlayerInputManager;

/**
 * The game main controller.
 */
public final class GameController extends EventBusConnection implements GameControllerInterface {

    private static final GameController INSTANCE = new GameController();

    private static final Vec2 PLAYER_POSITION = new Vec2(CommonStrings.WINDOW_WIDTH / 2, (float) (CommonStrings.WINDOW_HEIGHT * 0.1));
    private static final long FPS = 60;

    public static final double VICTORY_HEIGHT = 3000f;

    private PlatformGenerator platformGenerator;
    private EnemyGenerator enemyGenerator;
    private CoinGenerator coinGenerator;
    private PlayerInputManager input;
    private HUD hud;
    private GameModel model;
    private GameView view;

    private int step;
    private Level level;
    private boolean victory;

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
            if (model == null) {
                Log.add("NEW LEVEL");
                this.level = optionalLevel.get();
                view = new GameView(FPS, this);
                view.init();
                model = new GameModel(FPS, level);
                model.createPlayer(playerCharacter, PLAYER_POSITION);
                final UserDataInterface data = CurrentUser.getInstance().getUser().getUserData();
                hud = new HUDImpl(data.getMaxHeight(), data.getCoin());
                input = new PlayerInputManager(view.getScene());
                input.addListeners(view.getScene());
                platformGenerator = new PlatformGenerator(level);
                platformGenerator.initLevel();
                enemyGenerator = new EnemyGenerator(level);
                enemyGenerator.init();
                coinGenerator = new CoinGenerator(level, CoinType.SIMPLE);
                victory = false;
            } else {
                Log.add("new game");
                this.level = optionalLevel.get();
                view.init();
                model.resetWorld();
                model.createPlayer(playerCharacter, PLAYER_POSITION);
                final UserDataInterface data = CurrentUser.getInstance().getUser().getUserData();
                hud = new HUDImpl(data.getMaxHeight(), data.getCoin());
                input.addListeners(view.getScene());
                platformGenerator.initLevel();
                enemyGenerator.init();
                victory = false;
            }
        } else {
            throw new IllegalArgumentException("Null level exception");
        }
    }

    @Override
    public void tick() {
        step++;
        model.updateWorld();
        view.getCamera().update();
        model.updateEntities();
        platformGenerator.update();
        enemyGenerator.update();
        coinGenerator.update();

        double currentPhyY = model.getPlayer().getPhysicPosition().y;
        checkVictory(currentPhyY);

        hud.setMaxHeight((int) Math.round(model.getMaxHeight()));

        model.checkEntitiesToDelete();
        //model.deleteEntities();

        if (model.isPlayerDead()) {
            gameOver();
        }
    }

    @Override
    public void resumeGame() {
        view.timerStart();
        input.addListeners(view.getScene());
    }

    @Override
    public void stopGame() {
        view.timerStop();
        model.resetWorld();
        input.removeListeners(view.getScene());
    }

    /**
     * Pauses the game.
     */
    public void pauseGame() {
        view.timerStop();
        input.removeListeners(view.getScene());
    }

    private void gameOver() {
        CurrentUser.getInstance().getUser().getUserData().setCoin(hud.getCoins());
        Log.add("Max = " + hud.getMaxHeight());
        CurrentUser.getInstance().getUser().getUserData().setMaxHeight(hud.getMaxHeight());
        //getBus().unregister(this);
        FileUserManager.update(CurrentUser.getInstance().getUser());
        this.stopGame();
        //model.stop();
        Log.add("Game over");
        sendMsg(MsgStrings.END_GAME);
        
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

    @Override
    public int getStep() {
        return step;
    }

    @Override
    public GameView getGameView() {
        return this.view;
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
    public void sendMsg(final String msg) {
        switch (msg) {
        case MsgStrings.END_GAME:
            Log.add("END_GAME");
            this.stopGame();
            getBus().post(new SceneEvent(SceneType.END_GAME));
            //getBus().unregister(this);
            FileUserManager.update(CurrentUser.getInstance().getUser());
            break;
        case MsgStrings.PAUSE:
            Log.add("PAUSE");
            getBus().post(new SceneEvent(SceneType.GAME_MENU));
            getBus().unregister(this);
            this.pauseGame();
            FileUserManager.update(CurrentUser.getInstance().getUser());
            break;
        default:
            break;
        }
    }

    @Override
    public void handleKeyEvent(final EscEvent event) {
        this.sendMsg(MsgStrings.PAUSE);
    }

}
