package controller.menu;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import view.menu.StatisticsView;

/**
 * The statistic menu controller class. This class create a StatisticView and manage the events.
 */
public class StatisticMenu extends EventBusConnection implements Controller {

	private StatisticsView view;
	
	public StatisticMenu() {
		super();
		this.view = new StatisticsView();
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			switch (msg) {
				case MsgStrings.BACK:
					getBus().post(new SceneEvent(SceneType.MENU));
					getBus().unregister(view);
					getBus().unregister(this);
					break;
			}
		}
	}

	@Override
	public Scene getScene() {
		return view.getScene();
	}

}
