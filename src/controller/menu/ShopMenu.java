package controller.menu;

import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.CurrentUser;
import view.menu.ShopView;

public class ShopMenu extends EventBusConnection implements Controller {

	private ShopView view;
	
	public ShopMenu() {
		super();
		this.view = new ShopView();
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass())) {
			String msg = event.getMsg();
			
			switch (msg) {
				case MsgStrings.BUY_CHARACTER:
					CurrentUser.getInstance().getUser().getUserData().addCharacter(view.getSelectedPlayer());
					CurrentUser.getInstance().getUser().getUserData().addCoin(-1 * view.getSelectedPlayer().getCost());
					System.out.println(CurrentUser.getInstance().getUser().getUserData().getCharacters());
					view.updateBtnActivation();
					break;
				case MsgStrings.BACK:
					getBus().post(new SceneEvent(SceneType.MENU));
					getBus().unregister(view);
					getBus().unregister(this);
					break;
				default:
					break;
			}
		}
	}

	@Override
	public Scene getScene() {
		return view.getScene();
	}

}
