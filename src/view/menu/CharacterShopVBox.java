package view.menu;

import java.util.Arrays;

import common.MsgStrings;
import common.events.MsgEvent;
import enumerators.PlayerCharacter;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public abstract class CharacterShopVBox extends VBox {
	
	private final Button buyBtn;
	private final PlayerCharacter character;
	
	public CharacterShopVBox(final PlayerCharacter character, final double coin) {
		super();
		this.character = character;
		
		final ImageView img = new ImageView(new Image("images/" + character.getImageName()));
		
		final HBox infoBox = new HBox();
		final Label coinLabel = new Label(String.valueOf(character.getCost()));
		
		buyBtn = new Button("buy");
		buyBtn.setOnAction(e -> this.setAction());
		Arrays.asList(PlayerCharacter.values()).forEach(e ->{
			this.checkEnabled(e);
		});
		checkTooExpensive(coin);
		
		infoBox.getChildren().addAll(coinLabel, buyBtn);
		this.getChildren().addAll(img, infoBox);
		this.setId("characters");
	}

	public void checkEnabled(final PlayerCharacter character) {
		if(character.equals(this.character)) {
			buyBtn.setDisable(true);
		}
	};
	
	public void checkTooExpensive(final double coin) {
		if(coin < this.character.getCost()) {
			buyBtn.setDisable(true);
		}
	}
	
	public abstract void setAction();
	
	public MsgEvent getMsgEvent() {
		return new MsgEvent(MsgStrings.BUY_CHARACTER);
	}
}
