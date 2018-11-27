package controller;

import com.google.common.eventbus.Subscribe;

import common.events.MsgEvent;

public interface MsgEventHandler {

	@Subscribe
	public void handleMsgEvent(MsgEvent event);
}
