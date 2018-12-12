package controller.menu;

import java.util.Arrays;

import common.MsgStrings;
import common.SceneEventBusConnection;
import enumerators.Level;
import enumerators.SceneType;
import model.user.CurrentUser;
import view.BackgroundMusic;
import view.GenericView;
import view.menu.MainMenuView;

/**
 * The main menu controller class. This class create the MainMenuView.
 */
public class MainMenu extends SceneEventBusConnection implements Controller {

    private final MainMenuView view;

    /**
     * MainMenu constructor.
     */
    public MainMenu() {
        super();
        this.view = new MainMenuView(this, CurrentUser.getInstance().getUser().getUserData().getLevel().ordinal());
        this.view.setTitle(CurrentUser.getInstance().getUser().getUserProfile().getUsername());
        this.view.setInfo(CurrentUser.getInstance().getUser().getUserData().getCoin(), CurrentUser.getInstance().getUser().getUserData().getMaxHeight());
    }

    @Override
    public final GenericView getView() {
        return view;
    }

    @Override
    public final void sendMsg(final String msg) {
        switch (msg) {
        case MsgStrings.SWITCH_AUDIO_MODE:
            BackgroundMusic.getInstance().switchAudioMode();
            break;
        case MsgStrings.STATISTICS:
            this.postSceneAndUnregister(SceneType.STATISTICS);
            break;
        case MsgStrings.SHOP:
            this.postSceneAndUnregister(SceneType.SHOP);
            break;
        default:
            Arrays.asList(Level.values()).forEach(e -> {
                if (e.toString().equals(msg)) {
                    CurrentUser.getInstance().setCurrentLevel(e);
                    this.postSceneAndUnregister(SceneType.NEW_GAME);
                }
            });
            break;
        }
    }

}
