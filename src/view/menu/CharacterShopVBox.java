package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import enumerators.PlayerCharacter;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import model.CurrentUser;
import model.UserDataInterface;
import view.GenericView;

public abstract class CharacterShopVBox extends BorderPane {
	
	private final Button buyBtn;
	private final Button selectBtn;
	private final PlayerCharacter character;
	
	public CharacterShopVBox(final PlayerCharacter character, final GenericView view) {
		super();
		this.character = character;
		
		final ImageView img = new ImageView(new Image("images/" + character.getImageName()));
		
		final HBox infoBox = new HBox();
		final Label coinLabel = new Label(String.valueOf(character.getCost()));
		
		buyBtn = new Button(MsgStrings.BUY_CHARACTER);
		buyBtn.setOnAction(e -> {
			this.selectCharacter();
			view.getController().sendMsgEvent(new MsgEvent(MsgStrings.BUY_CHARACTER));
		});
		
		selectBtn = new Button(MsgStrings.SET_CHARACTER);
		selectBtn.setDisable(true);
		selectBtn.setOnAction(e -> {
				this.selectCharacter();
				view.getController().sendMsgEvent(new MsgEvent(MsgStrings.SET_CHARACTER));
		});
		
		infoBox.getChildren().addAll(coinLabel, buyBtn, selectBtn);
		this.setCenter(img);
		this.setBottom(infoBox);
		this.setId("characters");
	}

	/**
	 * Disable set button of current or locked characters, enable other
	 * Disable buy button if character is unlocked
	 */
	public void setButtonActivation() {
		final UserDataInterface data = CurrentUser.getInstance().getUser().getUserData();
		if(data.getCharacters().contains(character)) {
			buyBtn.setDisable(true);
			if(character.equals(data.getCurrentCharacter())) {
				selectBtn.setDisable(true);
			}
			else {
				selectBtn.setDisable(false);
			}
		}
		else {
			buyBtn.setDisable(false);
			selectBtn.setDisable(true);
		}
		this.checkTooExpensive();
	}
	
	public void setBuyActivation(final Boolean active) {
		buyBtn.setDisable(active);
	}
	
	public void setSelectActivation(final Boolean active) {
		selectBtn.setDisable(active);
	}
	
	public void checkTooExpensive() {
		final Double coin = CurrentUser.getInstance().getUser().getUserData().getCoin();
		if(coin < this.character.getCost()) {
			buyBtn.setDisable(true);
		}
	}
	
	public abstract void selectCharacter();

	public PlayerCharacter getCharacter() {
		return character;
	}
}
