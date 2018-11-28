package common;

import com.google.common.eventbus.EventBus;

/**
 * An abstract class that easily allows to be register on the main EventBusWrapper
 */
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
