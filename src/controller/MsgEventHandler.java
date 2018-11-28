package controller;

import com.google.common.eventbus.Subscribe;

import common.events.MsgEvent;

/**
 * Allows to manage MsgEvents from the EventBus
 */
public interface MsgEventHandler {

	@Subscribe
	public void handleMsgEvent(MsgEvent event);
}
