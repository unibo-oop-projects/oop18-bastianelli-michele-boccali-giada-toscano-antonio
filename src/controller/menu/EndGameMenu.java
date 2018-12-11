package controller.menu;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.SceneEvent;
import enumerators.SceneType;
import view.GenericView;
import view.menu.EndGameView;

/**
 * EndGame controller. It extends Controller interface and is register in the EventBus.
 * Create and handle the EndGameView
 */
public class EndGameMenu extends EventBusConnection implements Controller {

    private final EndGameView view;

    /**
     * EndGame constructor.
     */
    public EndGameMenu() {
        super();
        view = new EndGameView(this);
    }

    @Override
    public final void sendMsg(final String msg) {
        switch (msg) {
        case MsgStrings.MENU:
            getBus().post(new SceneEvent(SceneType.MENU));
            getBus().unregister(this);
            break;
        case MsgStrings.RESTART:
            getBus().post(new SceneEvent(SceneType.NEW_GAME));
//            GameController.getInstance().initNewGame(
//                    CurrentUser.getInstance().getUser().getUserData().getCurrentCharacter(),
//                    CurrentUser.getInstance().getCurrentLevel());
            getBus().unregister(this);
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
