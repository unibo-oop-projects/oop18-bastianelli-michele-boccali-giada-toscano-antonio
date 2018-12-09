package common.events;

/**
 * Represent an event with a string message.
 */
public class MsgEvent implements Event {

    private final String msg;

    /**
     * Constructor of a MsgEvent.
     * 
     * @param msg : the string message
     */
    public MsgEvent(final String msg) {
        super();
        this.msg = msg;
    }

    /**
     * Get event's message.
     * 
     * @return a String with a message
     */
    public String getMsg() {
        return msg;
    }

}
