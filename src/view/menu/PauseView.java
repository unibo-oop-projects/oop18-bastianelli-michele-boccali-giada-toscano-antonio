package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import view.GenericView;

public class PauseView extends GenericView {
	
	public PauseView() {
		super();
		VBox box = new VBox();
		super.init(box);
		
		AudioButton audioBtn = new AudioButton() {
			public void setAction() {
				getBus().post(new MsgEvent(MsgStrings.SWITCH_AUDIO_MODE, this.getClass()));
			}
		};
		
		Button resume = new Button(MsgStrings.RESUME.toString());
		resume.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.BACK, this.getClass())));
		
		Button menu = new Button(MsgStrings.MENU.toString());
		menu.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.MENU, this.getClass())));
		
		box.getChildren().addAll(resume, menu, audioBtn.getButton());
	}

}
