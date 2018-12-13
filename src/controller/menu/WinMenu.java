package controller.menu;

import common.MsgStrings;
import controller.GameController;
import enumerators.SceneType;
import model.user.CurrentUser;
import view.BackgroundMusic;
import view.GenericView;
import view.menu.WinView;

/**
 * The pause menu controller. This class create and handle the PauseView.
 */
public class WinMenu extends AbstractMenuController {

    private final WinView view;

    /**
     * PauseMenu constructor.
     */
    public WinMenu() {
        super();
        view = new WinView(this);
        this.view.setInfo(CurrentUser.getInstance().getUser().getUserData().getCoin(), CurrentUser.getInstance().getUser().getUserData().getMaxHeight());
   }

    @Override
    public final void sendMsg(final String msg) {
        switch (msg) {
        case MsgStrings.RESUME:
            this.postSceneAndUnregister(SceneType.RESUME_GAME);
            break;
        case MsgStrings.SWITCH_AUDIO_MODE:
            BackgroundMusic.getInstance().switchAudioMode();
            break;
        case MsgStrings.MENU:
            GameController.getInstance().gameOver();
            this.postSceneAndUnregister(SceneType.MENU);
            break;
        case MsgStrings.NEXT_LEVEL:
            CurrentUser.getInstance().setNextCurrentLevel();
            GameController.getInstance().gameOver();
            this.postSceneAndUnregister(SceneType.NEW_GAME);
            break;
        default:
            break;
        }
    }

    @Override
    public final GenericView getView() {
        return view;
    }

}
