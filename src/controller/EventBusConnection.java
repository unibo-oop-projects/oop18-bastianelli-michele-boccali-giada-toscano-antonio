package controller;

import com.google.common.eventbus.EventBus;

public abstract class EventBusConnection {

	public EventBusConnection() {
		EventBusWrapper.getInstance().getBus().register(this);
	}

	public EventBus getBus() {
		return EventBusWrapper.getInstance().getBus();
	}

	

}
