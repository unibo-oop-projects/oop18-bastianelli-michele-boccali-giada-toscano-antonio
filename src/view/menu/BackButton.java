package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import javafx.scene.control.Button;
import view.GenericView;

public class BackButton {

	private final Button b;
	
	public BackButton(final GenericView view) {
		b = new Button(MsgStrings.BACK.toString()); 
		b.setOnAction(e ->	view.getController().sendMsgEvent(this.getMsgEvent()));
	}

	public Button getButton() {
		return b;
	}

	public MsgEvent getMsgEvent() {
		return new MsgEvent(MsgStrings.BACK);
	}
	
	
}
