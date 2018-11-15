package controller;

import com.google.common.eventbus.EventBus;

import common.Log;
import common.MsgEvent;
import common.MsgStrings;
import javafx.scene.Scene;
import view.MainMenuView;

public class MainMenuController extends EventBusConnection implements ViewController {

	private MainMenuView view;
	
	public MainMenuController(EventBus bus) {
		super(bus);
		this.view = new MainMenuView(bus);
	}

	@Override
	public Scene getScene() {
		return view.getScene();
	}

	@Override
	public void handelMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			
			switch (msg) {
				case MsgStrings.LEVEL:
					view.getLevel();
					Log.add(String.valueOf(view.getLevel()));
					break;
				case MsgStrings.REGISTER:
					break;
			}
		}
	}

}
