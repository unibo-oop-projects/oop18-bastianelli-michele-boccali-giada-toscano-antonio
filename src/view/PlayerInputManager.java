package view;

import static javafx.scene.input.KeyCode.LEFT;
import static javafx.scene.input.KeyCode.RIGHT;

import java.util.HashSet;
import java.util.Set;

import common.EventBusConnection;
import common.Log;
import common.events.MovementEvent;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class PlayerInputManager extends EventBusConnection {
	
	//private Optional<ComandableEntity> listener = Optional.empty();
	private final Set<KeyCode> pressedKeys = new HashSet<>();
	private static final KeyCode LEFT_KEY = KeyCode.A;
	private static final KeyCode RIGHT_KEY = KeyCode.D;
	
	public PlayerInputManager(final Scene scene) {
		super();
		//this.listener = Optional.of(listener);
		scene.addEventHandler(KeyEvent.KEY_PRESSED, this::keyPressed);
		scene.addEventHandler(KeyEvent.KEY_RELEASED, this::keyPressed);
	}
	
//	public void removeListener() {
//		this.listener = Optional.empty();
//	}

	private void keyPressed(final KeyEvent event) {
		if (event.getEventType().equals(KeyEvent.KEY_PRESSED)) {
			pressedKeys.add(event.getCode());
		} else if (event.getEventType().equals(KeyEvent.KEY_RELEASED)) {
			pressedKeys.remove(event.getCode());
		}
		this.getBus().post(new MovementEvent(keyToDirection()));
		//notify(listener -> listener.handleInputEvent(KeyToDirection()));
	}
		
	private Point2D keyToDirection() {
        Point2D direction = Point2D.ZERO;
        if (pressedKeys.contains(RIGHT_KEY) || pressedKeys.contains(RIGHT)) {
            direction = direction.add(1, 0);
            Log.add("dx");
        }
        if (pressedKeys.contains(LEFT_KEY) || pressedKeys.contains(LEFT)) {
            direction = direction.add(-1, 0);
            Log.add("sx");
        }
        return direction;
	}
	
//	private void notify(final Consumer<ComandableEntity> notification) {
//		listener.ifPresent(notification::accept);
//	}

}