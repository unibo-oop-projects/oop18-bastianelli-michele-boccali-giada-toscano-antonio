package view.menu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import common.MsgStrings;
import common.events.MsgEvent;
import controller.menu.Controller;
import enumerators.PlayerCharacter;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.TilePane;
import model.CurrentUser;
import view.GenericView;

public class ShopView extends GenericView {
	
	private PlayerCharacter characterSelected;

	private final List<CharacterShopVBox> charactersList;
	
	public ShopView(final Controller c) {
		super(c);
		final BorderPane box = new BorderPane();
		super.init(box);
		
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
		final Button back = new Button(MsgStrings.BACK.toString());
		back.setOnAction(ex -> super.getController().sendMsgEvent(new MsgEvent(MsgStrings.BACK)));
		
		charactersBox.getChildren().addAll(charactersList);
		box.setCenter(charactersBox);
		box.setBottom(back);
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
	
	public void setCharacterSelected(final PlayerCharacter characterSelected) {
		this.characterSelected = characterSelected;
	}
	
	/**
	 * Get character to buy
	 * @return
	 */
	public PlayerCharacter getSelectedPlayer() {
		return this.characterSelected;
	}
}