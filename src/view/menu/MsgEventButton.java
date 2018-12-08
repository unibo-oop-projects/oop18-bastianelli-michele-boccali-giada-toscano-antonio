package view.menu;

import view.GenericView;

/**
 * This class create a contrete AbstractEventBusButton that post a MsgEvent on the view's bus
 * when is pressed.
 * It  don't add other action.
 */
public class MsgEventButton extends AbstractEventBusButton {

	public MsgEventButton(final GenericView view, final String msgString) {
		super(view, msgString);
		this.getButton().setText(msgString);
	}

	@Override
	public void setAction() {}

}
