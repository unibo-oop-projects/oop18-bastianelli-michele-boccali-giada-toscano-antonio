package controller.menu;

import common.MsgStrings;
import enumerators.SceneType;
import model.user.CurrentUser;
import model.user.UserDataInterface;
import view.GenericView;
import view.menu.ShopView;

/**
 * Shop controller. It extends Controller interface and is register in the
 * EventBus. Create and handle the ShopView
 */
public class ShopMenu extends AbstractMenuController {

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
            CurrentUser.getInstance().getUser().addCharacter(view.getSelectedPlayer());
            CurrentUser.getInstance().getUser().subtractCoin(view.getSelectedPlayer().getCost());
            this.updateView();
            break;
        case MsgStrings.SET_CHARACTER:
            CurrentUser.getInstance().getUser().setCurrentCharacter(view.getSelectedPlayer());
            this.updateView();
            break;
        case MsgStrings.MENU:
            this.postSceneAndUnregister(SceneType.MENU);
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
        final UserDataInterface data = CurrentUser.getInstance().getUser();
        this.view.updateActivation(data.getCharacters(), data.getCurrentCharacter(), data.getCoin());

        this.view.setInfo(CurrentUser.getInstance().getUser().getCoin(), CurrentUser.getInstance().getUser().getMaxHeight());
    }

}
