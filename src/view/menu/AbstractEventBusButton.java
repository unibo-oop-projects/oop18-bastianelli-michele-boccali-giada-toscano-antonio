package view.menu;

import common.events.MsgEvent;
import javafx.scene.control.Button;
import view.GenericView;

public abstract class AbstractEventBusButton {

	private final Button b;
	private final String msgString;
	
	public AbstractEventBusButton(final GenericView view, final String msgString) {
		this.msgString = msgString;
		b = new Button(); 
		b.setOnAction(e -> {
			this.setAction();
			view.getController().sendMsgEvent(this.getMsgEvent());
		});
	}
	
	public abstract void setAction();
	
	public Button getButton() {
		return b;
	}
	
	public MsgEvent getMsgEvent() {
		return new MsgEvent(msgString);
	}
}
