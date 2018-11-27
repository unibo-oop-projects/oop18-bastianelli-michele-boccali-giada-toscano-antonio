package controller;

import com.google.common.eventbus.Subscribe;
import common.MsgEvent;

public interface MsgEventHandler {

	@Subscribe
	public void handleMsgEvent(MsgEvent event);
}
