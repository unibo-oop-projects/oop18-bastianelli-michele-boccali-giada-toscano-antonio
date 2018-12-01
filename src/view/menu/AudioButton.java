package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public abstract class AudioButton {

	private final Image FIRST = new Image("images/sound.png", 25, 25, true, true);
	private final Image SECOND = new Image("images/mute.png", 25, 25, true, true);
	
	private boolean isFirst = true;
	private final Button b;
	
	public AudioButton() {
		b = new Button(); 
		   
		b.setGraphic(new ImageView(FIRST));
		b.setOnAction(e -> {
			this.setAction();
			this.switchImages();
		});
	}
	
	public void switchImages() {
		isFirst = !isFirst;
		Image img;
		img = (isFirst? FIRST: SECOND);
		b.setGraphic(new ImageView(img));
	}
	
	public abstract void setAction();
	
	public Button getButton() {
		return b;
	}
	
	public MsgEvent getMsgEvent() {
		return new MsgEvent(MsgStrings.SWITCH_AUDIO_MODE);
	}
}
