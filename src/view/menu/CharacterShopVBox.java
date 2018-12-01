package view.menu;

import java.util.Set;

import enumerators.PlayerCharacter;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public abstract class CharacterShopVBox extends VBox{

	private Button buyBtn;
	private Label coinLabel;
	private PlayerCharacter character;
	private ImageView img;
	
	public CharacterShopVBox(PlayerCharacter character) {
		this.character = character;
		img = new ImageView(new Image("images/" + character.getImageName()));
		final HBox infoBox = new HBox();
		coinLabel = new Label(String.valueOf(character.getCost()));
		buyBtn = new Button("buy");
		buyBtn.setOnAction(e -> this.setAction());
		infoBox.getChildren().addAll(coinLabel, buyBtn);
		this.getChildren().addAll(img, infoBox);
	}

	public void checkEnabled(final Set<PlayerCharacter> characters, final double coin) {
		if(characters.contains(character) || coin < character.getCost()) {
			buyBtn.setDisable(true);
		}
	};
	
	public abstract void setAction();
}
