package common.events;

/**
 * Event with a message string and the name of the souce that generate the event.
 */
public class MsgEvent implements Event {

	private String msg;
	private Class<?> source;

	public MsgEvent(String msg, Class<?> source) {
		super();
		this.msg = msg;
		this.source = source;
	}

	public Class<?> getSource() {
		return source;
	}

	public String getMsg() {
		return msg;
	}
	
}
