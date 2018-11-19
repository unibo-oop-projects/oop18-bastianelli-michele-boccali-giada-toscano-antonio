package view;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import model.User;

public class MainMenuView implements View {

	private AnchorPane anchorPane;
	private BorderPane borderPane = new BorderPane();
	private Scene scene;
	private EventBus bus;
	private int level = 0;
	
	public MainMenuView(EventBus bus) {
		this.bus = bus;
		anchorPane = new AnchorPane();
		scene = new Scene(anchorPane);
		anchorPane.getChildren().add(borderPane);
		
		//center
		int levels = User.getUser().getUserData().getLevel();
		List<Button> levelBtns = createLevelButtons(levels);
		TilePane levelBox = new TilePane();
		
		HBox other = new HBox();
		
		Button statisticBtn = new Button(MsgStrings.STATISTICS.toString());
		statisticBtn.setOnAction(ev -> bus.post(new MsgEvent(MsgStrings.STATISTICS, this.getClass().getName())));
		
		Button volumeBtn = new Button("Volume");
		volumeBtn.setOnAction(ev -> {
			if (Settings.getInstance().isVolumeOn()) {
				bus.post(new MsgEvent(MsgStrings.VOLUME_OFF, this.getClass().getName()));
			}
			else {
				bus.post(new MsgEvent(MsgStrings.VOLUME_ON, this.getClass().getName()));
			}
		});
		
		other.getChildren().addAll(statisticBtn, volumeBtn);
		
		levelBox.getChildren().addAll(levelBtns);
		
		borderPane.setCenter(levelBox);
		borderPane.setBottom(other);
	}

	private List<Button> createLevelButtons(int number) {
		List<Button> buttons = new ArrayList<Button>();
		IntStream.range(0, number).forEach(e -> {
			Button b = new Button(MsgStrings.LEVEL + (e + 1));
			buttons.add(b);
			b.setOnAction(ev -> {
				this.level = e + 1;
				bus.post(new MsgEvent(MsgStrings.LEVEL, this.getClass().getName()));
			});
		});
		return buttons;
	}
	
	public int getLevel() {
		return level;
	}

	@Override
	public Scene getScene() {
		return this.scene;
	}

}
