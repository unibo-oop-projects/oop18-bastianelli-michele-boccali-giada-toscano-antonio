package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import controller.menu.Controller;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import view.GenericView;

public class PauseView extends GenericView {
	
	public PauseView(final Controller c) {
		super(c);
		final VBox box = new VBox();
		super.init(box);
		
		final AudioButton audioBtn = new AudioButton() {
			public void setAction() {
				PauseView.super.getController().sendMsgEvent(this.getMsgEvent());
			}
		};
		
		final Button resume = new Button(MsgStrings.RESUME.toString());
		resume.setOnAction(e -> super.getController().sendMsgEvent(new MsgEvent(MsgStrings.BACK)));
		
		final Button menu = new Button(MsgStrings.MENU.toString());
		menu.setOnAction(e -> super.getController().sendMsgEvent(new MsgEvent(MsgStrings.MENU)));
		
		box.getChildren().addAll(resume, menu, audioBtn.getButton());
	}

}
