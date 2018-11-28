package view.menu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import enumerators.Level;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import model.CurrentUser;

public class MainMenuView extends EventBusConnection implements View {

	private static final String WELCOME = "Welcome ";
	private static final String SCORE = "Score: ";
	private static final String COIN = "Coin: ";
	
	private AnchorPane anchorPane;
	private BorderPane borderPane = new BorderPane();
	private Scene scene;
	private int level = 0;
	private Label title;
	private Label score;
	private Label coin;
	private String className = this.getClass().getName();
	
	public MainMenuView() {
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
		int levelUnlock = CurrentUser.getInstance().getUser().getUserData().getLevel().ordinal();
		List<Button> levelBtns = createLevelButtons(levelUnlock);
		TilePane levelBox = new TilePane();
		
		HBox other = new HBox();
		
		Button statisticBtn = new Button(MsgStrings.STATISTICS.toString());
		statisticBtn.setOnAction(ev -> getBus().post(new MsgEvent(MsgStrings.STATISTICS, className)));
		
		AudioButton audioBtn = new AudioButton() {
			public void setAction() {
				getBus().post(new MsgEvent(MsgStrings.SWITCH_AUDIO_MODE, className));
			}
		};
		
		other.getChildren().addAll(statisticBtn, audioBtn.getButton());
		
		levelBox.getChildren().addAll(levelBtns);
		
		borderPane.setCenter(levelBox);
		borderPane.setBottom(other);
	}

	private List<Button> createLevelButtons(int unlocked) {
		List<Button> buttons = new ArrayList<Button>();
		Arrays.asList(Level.values()).forEach(e -> {
			Button b = new Button(e.toString());
			buttons.add(b);
			b.setOnAction(ev -> {
				getBus().post(new MsgEvent(e.toString(), className));
			});
			if(e.ordinal() > unlocked) {
				b.setDisable(true);
			};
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
