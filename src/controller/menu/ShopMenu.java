package controller.menu;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.SceneEvent;
import enumerators.SceneType;
import model.user.CurrentUser;
import model.user.UserDataInterface;
import view.GenericView;
import view.menu.ShopView;

/**
 * Shop controller. It extends Controller interface and is register in the
 * EventBus. Create and handle the ShopView
 */
public class ShopMenu extends EventBusConnection implements Controller {

    private final ShopView view;

    /**
     * ShopMenu constructor.
     */
    public ShopMenu() {
        super();
        this.view = new ShopView(this);
        this.updateView();
    }

    @Override
    public final void sendMsg(final String msg) {
        switch (msg) {
        case MsgStrings.BUY_CHARACTER:
            CurrentUser.getInstance().getUser().getUserData().addCharacter(view.getSelectedPlayer());
            CurrentUser.getInstance().getUser().getUserData().subtractCoin(view.getSelectedPlayer().getCost());
            this.updateView();
            break;
        case MsgStrings.SET_CHARACTER:
            CurrentUser.getInstance().getUser().getUserData().setCurrentCharacter(view.getSelectedPlayer());
            this.updateView();
            break;
        case MsgStrings.MENU:
            getBus().post(new SceneEvent(SceneType.MENU));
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

    private void updateView() {
        final UserDataInterface data = CurrentUser.getInstance().getUser().getUserData();
        this.view.updateActivation(data.getCharacters(), data.getCurrentCharacter(), data.getCoin());

        this.view.setInfo(CurrentUser.getInstance().getUser().getUserData().getCoin(), CurrentUser.getInstance().getUser().getUserData().getMaxHeight());
    }

}
