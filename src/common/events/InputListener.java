package common.events;

import java.util.EventListener;

import enumerators.MovementDirection;

public interface InputListener extends EventListener {
	
	void handleMoveEvent(MovementDirection left);
}
