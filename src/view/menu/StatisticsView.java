package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import view.GenericView;

public class StatisticsView extends GenericView {

	public StatisticsView() {
		super();
		VBox box = new VBox();
		super.init(box);
		
		//creare button con msg associato nel set on action. passato nel costruttore
		Button back = new Button(MsgStrings.BACK.toString());
		back.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.BACK, this.getClass().getName())));
		
		box.getChildren().addAll(back);
	}

}
