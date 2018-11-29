package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import view.GenericView;

public class GameMenuView extends GenericView {
	
	private String className = this.getClass().getName();
	
	public GameMenuView() {
		super();
		VBox box = new VBox();
		super.init(box);
		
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
	}

}
