package controller.menu;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.SceneEvent;
import enumerators.SceneType;
import model.user.CurrentUser;
import view.GenericView;
import view.menu.EndGameView;

/**
 * EndGame controller. It extends Controller interface and is register in the
 * EventBus. Create and handle the EndGameView
 */
public class EndGameMenu extends EventBusConnection implements Controller {

    private final EndGameView view;

    /**
     * EndGame constructor.
     */
    public EndGameMenu() {
        super();
        view = new EndGameView(this);
        this.view.getInfo().setCoin(String.valueOf(CurrentUser.getInstance().getUser().getUserData().getCoin()));
        this.view.getInfo().setScore(String.valueOf(CurrentUser.getInstance().getUser().getUserData().getMaxHeight()));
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
