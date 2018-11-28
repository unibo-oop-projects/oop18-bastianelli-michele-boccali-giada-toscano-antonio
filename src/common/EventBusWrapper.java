package common;

import com.google.common.eventbus.EventBus;

/**
 * Create a singleton EventBus.
 */
public final class EventBusWrapper {
	
	private EventBus bus;
	
	private static final EventBusWrapper INSTANCE = new EventBusWrapper();
	
	private EventBusWrapper() {
		bus = new EventBus();
	}
	
	public static EventBusWrapper getInstance() {
		return INSTANCE;
	}
	
	public EventBus getBus() {
		return this.bus;
	}
	
}
