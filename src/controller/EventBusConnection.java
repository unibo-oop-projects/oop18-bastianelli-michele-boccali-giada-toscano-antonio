package controller;

import com.google.common.eventbus.EventBus;

public abstract class EventBusConnection {

	public EventBusConnection() {
		register();
	}

	public EventBus getBus() {
		return EventBusWrapper.getInstance().getBus();
	}

	public void register() {
		EventBusWrapper.getInstance().getBus().register(this);
	}
	
	public void unregister() {
		EventBusWrapper.getInstance().getBus().unregister(this);
	}
}
