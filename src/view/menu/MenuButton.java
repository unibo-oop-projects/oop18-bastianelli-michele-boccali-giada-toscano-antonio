package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import javafx.scene.control.Button;
import view.GenericView;

public class MenuButton {

	private final Button b;
	
	public MenuButton(final GenericView view) {
		b = new Button(MsgStrings.MENU.toString()); 
		b.setOnAction(e ->	view.getController().sendMsgEvent(this.getMsgEvent()));
	}

	public Button getButton() {
		return b;
	}

	public MsgEvent getMsgEvent() {
		return new MsgEvent(MsgStrings.MENU);
	}
	
	
}
