package controller.menu;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.SceneEvent;
import enumerators.SceneType;
import model.user.CurrentUser;
import view.GenericView;
import view.menu.StatisticsView;

/**
 * The statistic menu controller class. This class create a StatisticView and
 * manage the events.
 */
public class StatisticMenu extends EventBusConnection implements Controller {

    private final StatisticsView view;

    /**
     * StatisticMenu contructor.
     */
    public StatisticMenu() {
        super();
        this.view = new StatisticsView(this, CurrentUser.getInstance().getUser().getPublicInfo());
    }

    @Override
    public final void sendMsg(final String msg) {
        if (msg.equals(MsgStrings.MENU)) {
            getBus().post(new SceneEvent(SceneType.MENU));
            getBus().unregister(this);
        }
    }

    @Override
    public final GenericView getView() {
        return view;
    }

}
