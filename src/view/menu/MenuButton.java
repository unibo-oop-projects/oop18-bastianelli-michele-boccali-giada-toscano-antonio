package view.menu;

import common.MsgStrings;
import view.AbstractEventBusButton;
import view.GenericView;

public class MenuButton extends AbstractEventBusButton {

	public MenuButton(final GenericView view) {
		super(view, MsgStrings.MENU);
	}

	@Override
	public void setAction() {}

}
