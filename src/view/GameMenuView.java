package view;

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
	
	public GameMenuView() {
		super();
		
		anchor = new AnchorPane();
		scene = new Scene(anchor);
		
		VBox box = new VBox();
		
		/*Button volumeBtn = new Button("Volume");
		volumeBtn.setOnAction(ev -> {
			if (BackgroundMusic.getInstance().isAudioOn()) {
				getBus().post(new MsgEvent(MsgStrings.SWITCH_AUDIO_MODE, this.getClass().getName()));
			}
			else {
				getBus().post(new MsgEvent(MsgStrings.VOLUME_ON, this.getClass().getName()));
			}
		});*/
		
		Button resume = new Button(MsgStrings.RESUME.toString());
		resume.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.BACK, this.getClass().getName())));
		
		Button menu = new Button(MsgStrings.MENU.toString());
		menu.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.MENU, this.getClass().getName())));
		
		
		box.getChildren().addAll(resume, menu);
		anchor.getChildren().add(box);
	}
	
	@Override
	public Scene getScene() {
		return this.scene;
	}

}
