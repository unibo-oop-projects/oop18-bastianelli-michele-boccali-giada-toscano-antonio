package view.menu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import common.MsgStrings;
import controller.menu.Controller;
import enumerators.PlayerCharacter;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import model.CurrentUser;
import view.GenericView;

public class ShopView extends GenericView {
	
	private PlayerCharacter characterSelected;
	private final List<CharacterShopVBox> charactersList;
	
	public ShopView(final Controller c) {
		super(c);
		final BorderPane box = new BorderPane();
		super.init(box, 20.0, 40.0, 20.0, 20.0);
		
		//top
		final Label title = new Label(MsgStrings.SHOP);
		title.setId("title");
		final HBox titleBox = new HBox();
		titleBox.getChildren().add(title);
		
		//center
		final TilePane charactersBox = new TilePane();
		charactersList = new ArrayList<>();
		final double coin = CurrentUser.getInstance().getUser().getUserData().getCoin();
		Arrays.asList(PlayerCharacter.values()).forEach(player -> {
			charactersList.add( new CharacterShopVBox(player, coin) {
				@Override
				public void setAction() {
					setCharacterSelected(player);
					ShopView.super.getController().sendMsgEvent(this.getMsgEvent());
				}
			});
		});
		charactersBox.getChildren().addAll(charactersList);
		
		//buttom
		final BackButton backBtn = new BackButton(this);
		final HBox buttonBox = new HBox();
		buttonBox.getChildren().add(backBtn.getButton());
		
		
		box.setTop(titleBox);
		box.setCenter(charactersBox);
		box.setBottom(buttonBox);
	}
	
	/**
	 * Disable buy button if there aren't enought coin or if character is unlocked
	 */
	public void updateBtnActivation() {
		for (final CharacterShopVBox characterShopVBox : charactersList) {
			Arrays.asList(PlayerCharacter.values()).forEach(e ->{
				characterShopVBox.checkEnabled(e);
			});
			characterShopVBox.checkTooExpensive(CurrentUser.getInstance().getUser().getUserData().getCoin());
		}
	}
	
	/**
	 * Set character to buy
	 * @param characterSelected from view
	 */
	protected void setCharacterSelected(final PlayerCharacter characterSelected) {
		this.characterSelected = characterSelected;
	}
	
	/**
	 * Get character to buy from the shop
	 * @return
	 */
	public PlayerCharacter getSelectedPlayer() {
		return this.characterSelected;
	}
}