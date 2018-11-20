package view;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
import controller.EventBusConnection;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class GameMenuView extends EventBusConnection implements View {
	
	private Scene scene;
	private AnchorPane anchor;
	
	public GameMenuView(EventBus bus) {
		super(bus);
		
		anchor = new AnchorPane();
		scene = new Scene(anchor);
		
		VBox box = new VBox();
		
		String volumeText = (Settings.getInstance().isVolumeOn() ? MsgStrings.VOLUME_ON : MsgStrings.VOLUME_OFF);
		Button volumeBtn = new Button(volumeText);
		volumeBtn.setOnAction(ev -> {
			if (Settings.getInstance().isVolumeOn()) {
				bus.post(new MsgEvent(MsgStrings.VOLUME_OFF, this.getClass().getName()));
			}
			else {
				bus.post(new MsgEvent(MsgStrings.VOLUME_ON, this.getClass().getName()));
			}
		});
		
		Button resume = new Button(MsgStrings.RESUME.toString());
		resume.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.BACK, this.getClass().getName())));
		
		Button menu = new Button(MsgStrings.MENU.toString());
		menu.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.MENU, this.getClass().getName())));
		
		
		box.getChildren().addAll(resume, menu, volumeBtn);
		anchor.getChildren().add(box);
	}
	
	@Override
	public Scene getScene() {
		return this.scene;
	}

}
