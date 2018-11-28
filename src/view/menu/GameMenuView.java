package view.menu;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class GameMenuView extends EventBusConnection implements View {
	
	private Scene scene;
	private AnchorPane anchor;
	private String className = this.getClass().getName();
	
	public GameMenuView() {
		super();
		
		anchor = new AnchorPane();
		scene = new Scene(anchor);
		
		VBox box = new VBox();
		
		AudioButton audioBtn = new AudioButton() {
			public void setAction() {
				getBus().post(new MsgEvent(MsgStrings.SWITCH_AUDIO_MODE, className));
			}
		};
		
		Button resume = new Button(MsgStrings.RESUME.toString());
		resume.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.BACK, className)));
		
		Button menu = new Button(MsgStrings.MENU.toString());
		menu.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.MENU, className)));
		
		
		box.getChildren().addAll(resume, menu, audioBtn.getButton());
		anchor.getChildren().add(box);
	}
	
	@Override
	public Scene getScene() {
		return this.scene;
	}

}
