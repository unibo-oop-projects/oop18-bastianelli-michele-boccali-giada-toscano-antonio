package view.menu;

import java.util.ArrayList;
import java.util.List;

import common.MsgStrings;
import common.events.MsgEvent;
import controller.menu.Controller;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import model.CurrentUser;
import model.UserDataInterface;
import view.GenericView;

public class StatisticsView extends GenericView {

	private static final String COIN = "Coin: ";
	private static final String SCORE = "Score: ";
	private static final String LEVELS = "Max level unlocked: ";
	private static final String USERNAME = "Username: ";	
	private static final String CHARACTERS = "Characters unlocked: ";
	private static final String CURRENT_CHARACTERS = "Current character: ";
	
	public StatisticsView(final Controller c) {
		super(c);
		final VBox box = new VBox();
		super.init(box);
		
		final List<Label> listStat = new ArrayList<Label>(getStat());
		
		final Button back = new Button(MsgStrings.BACK.toString());
		back.setOnAction(e -> super.getController().sendMsgEvent(new MsgEvent(MsgStrings.BACK)));
		
		box.getChildren().addAll(listStat);
		box.getChildren().addAll(back);
	}
	
	
	private List<Label> getStat() {
		final UserDataInterface data = CurrentUser.getInstance().getUser().getUserData();
		
		final List<Label> list = new ArrayList<>();
		list.add(new Label(USERNAME + CurrentUser.getInstance().getUser().getUserProfile().getUsername()));
		list.add(new Label(COIN + data.getCoin()));
		list.add(new Label(SCORE + data.getScore()));
		list.add(new Label(LEVELS + data.getLevel()));
		list.add(new Label(CHARACTERS + data.getCharacters().toString()));
		list.add(new Label(CURRENT_CHARACTERS + data.getCurrentCharacter().name()));
		return list;
	}

}
