package common.events;

/**
 * Event with a string message.
 */
public class MsgEvent implements Event {

	private final String msg;

	public MsgEvent(final String msg) {
		super();
		this.msg = msg;
	}
	
	/**
	 * Get event message
	 * @return a String with a message
	 */
	public String getMsg() {
		return msg;
	}
	
}
