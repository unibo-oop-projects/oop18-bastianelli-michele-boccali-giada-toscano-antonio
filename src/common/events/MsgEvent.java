package common.events;

public class MsgEvent implements Event {

	private String msg;
	private String source;

	public MsgEvent(String msg, String source) {
		super();
		this.msg = msg;
		this.source = source;
	}

	public String getSource() {
		return source;
	}

	public String getMsg() {
		return msg;
	}
	
}
