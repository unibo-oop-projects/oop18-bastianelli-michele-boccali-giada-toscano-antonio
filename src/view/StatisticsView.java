package view;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
import controller.EventBusConnection;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class StatisticsView extends EventBusConnection implements View {

	private Scene scene;
	private AnchorPane anchor;
	
	public StatisticsView(EventBus bus) {
		super(bus);

		anchor = new AnchorPane();
		scene = new Scene(anchor);
		
		VBox box = new VBox();
		//creare button con msg associato nel set on action. passato nel costruttore
		Button back = new Button(MsgStrings.BACK.toString());
		back.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.BACK, this.getClass().getName())));
		
		box.getChildren().addAll(back);
		anchor.getChildren().add(box);
	}

	@Override
	public Scene getScene() {
		return this.scene;
	}

}
