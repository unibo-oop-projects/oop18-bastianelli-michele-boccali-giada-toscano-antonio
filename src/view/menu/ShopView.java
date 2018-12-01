package view.menu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import common.MsgStrings;
import common.events.MsgEvent;
import enumerators.PlayerCharacter;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.TilePane;
import model.CurrentUser;
import view.GenericView;

public class ShopView extends GenericView {
	
	private PlayerCharacter characterSelected = null;
	private List<CharacterShopVBox> charactersList;
	
	public ShopView() {
		super();
		final BorderPane box = new BorderPane();
		super.init(box);
		
		TilePane charactersBox = new TilePane();
		charactersList = new ArrayList<>();
		Arrays.asList(PlayerCharacter.values()).forEach(ev -> {
			charactersList.add( new CharacterShopVBox(ev) {
				@Override
				public void setAction() {
					characterSelected = ev;
					getBus().post(new MsgEvent(MsgStrings.BUY_CHARACTER, ShopView.class));
				}
			});
		});
		this.updateBtnActivation();
		Button back = new Button(MsgStrings.BACK.toString());
		back.setOnAction(ex -> getBus().post(new MsgEvent(MsgStrings.BACK, this.getClass())));
		
		
		charactersBox.getChildren().addAll(charactersList);
		box.setCenter(charactersBox);
		box.setBottom(back);
	}
	
	/**
	 * Disable buy button if there aren't enought coin or if character is unlocked
	 */
	public void updateBtnActivation() {
		for (CharacterShopVBox characterShopVBox : charactersList) {
			characterShopVBox.checkEnabled(CurrentUser.getInstance().getUser().getUserData().getCharacters(), 
							CurrentUser.getInstance().getUser().getUserData().getCoin());
		}
	}
	
	/**
	 * Get character to buy
	 * @return
	 */
	public PlayerCharacter getSelectedPlayer() {
		return this.characterSelected;
	}
}