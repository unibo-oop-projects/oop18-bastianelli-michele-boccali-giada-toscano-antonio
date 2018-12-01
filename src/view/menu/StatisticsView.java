package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import controller.menu.Controller;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import view.GenericView;

public class StatisticsView extends GenericView {

	public StatisticsView(final Controller c) {
		super(c);
		final VBox box = new VBox();
		super.init(box);
		
		//creare button con msg associato nel set on action. passato nel costruttore
		final Button back = new Button(MsgStrings.BACK.toString());
		back.setOnAction(e -> super.getController().sendMsgEvent(new MsgEvent(MsgStrings.BACK)));
		
		box.getChildren().addAll(back);
	}

}
