package view;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import model.User;

public class MainMenuView implements View {

	private static final String WELCOME = "Welcome ";
	private static final String SCORE = "Score: ";
	private static final String COIN = "Coin: ";
	
	private AnchorPane anchorPane;
	private BorderPane borderPane = new BorderPane();
	private Scene scene;
	private EventBus bus;
	private int level = 0;
	private Label title;
	private Label score;
	private Label coin;
	
	public MainMenuView(EventBus bus) {
		this.bus = bus;
		anchorPane = new AnchorPane();
		scene = new Scene(anchorPane);
		anchorPane.getChildren().add(borderPane);
		
		title = new Label();
		score = new Label("0");
		coin = new Label("0");
		VBox infoBox = new VBox();
		infoBox.getChildren().addAll(score, coin);
		
		borderPane.setLeft(infoBox);
		borderPane.setTop(title);
		
		//center
		int levels = User.getInstance().getUserData().getLevel();
		List<Button> levelBtns = createLevelButtons(levels);
		TilePane levelBox = new TilePane();
		
		HBox other = new HBox();
		
		Button statisticBtn = new Button(MsgStrings.STATISTICS.toString());
		statisticBtn.setOnAction(ev -> bus.post(new MsgEvent(MsgStrings.STATISTICS, this.getClass().getName())));
		
		String volumeText = (Settings.getInstance().isVolumeOn() ? MsgStrings.VOLUME_ON : MsgStrings.VOLUME_OFF);
		Button volumeBtn = new Button(volumeText);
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

	public void setTitle(String title) {
		this.title.setText(WELCOME + title);
	}
	
	public void setScore(String score) {
		this.score.setText(SCORE + score);
	}
	
	public void setCoin(String coin) {
		this.coin.setText(COIN + coin);
	}
	
	@Override
	public Scene getScene() {
		return this.scene;
	}

}
