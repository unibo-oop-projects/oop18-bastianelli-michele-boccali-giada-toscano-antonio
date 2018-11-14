package controller;

import com.google.common.eventbus.EventBus;

public abstract class EventBusConnection {

	private EventBus bus;
	
	public EventBusConnection(EventBus bus) {
		this.bus = bus;
		bus.register(this);
	}

	public EventBus getBus() {
		return bus;
	}

	

}
