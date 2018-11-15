package controller;

import com.google.common.eventbus.Subscribe;
import common.MsgEvent;

public interface ViewController extends Controller {

	@Subscribe
	public void handelMsgEvent(MsgEvent event);
}
