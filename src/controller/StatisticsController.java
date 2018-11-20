package controller;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
import common.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import view.StatisticsView;

public class StatisticsController extends EventBusConnection implements Controller, MsgEventHandler {

	private StatisticsView view;
	
	public StatisticsController(EventBus bus) {
		super(bus);
		this.view = new StatisticsView(bus);
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			
			switch (msg) {
				case MsgStrings.BACK:
					getBus().post(new SceneEvent(SceneType.MENU));
					break;
			}
		}
	}

	@Override
	public Scene getScene() {
		return view.getScene();
	}

}
