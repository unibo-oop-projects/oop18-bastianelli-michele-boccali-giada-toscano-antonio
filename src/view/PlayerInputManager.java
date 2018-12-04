package view;

import static javafx.scene.input.KeyCode.LEFT;
import static javafx.scene.input.KeyCode.RIGHT;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

import common.EventBusConnection;
import common.Log;
import controller.entities.ComandableEntity;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class PlayerInputManager extends EventBusConnection {
	
	private Optional<ComandableEntity> listener = Optional.empty();
	private Set<KeyCode> pressedKeys = new HashSet<>();
	private final static KeyCode LEFT_KEY = KeyCode.A;
	private final static KeyCode RIGHT_KEY = KeyCode.D;
	
	public PlayerInputManager(Scene scene, ComandableEntity listener) {
		this.listener = Optional.of(listener);
		scene.addEventHandler(KeyEvent.KEY_PRESSED, this::keyPressed);
		scene.addEventHandler(KeyEvent.KEY_RELEASED, this::keyPressed);
	}
	
	public void removeListener() {
		this.listener = Optional.empty();
	}

	private void keyPressed(final KeyEvent event) {
		if (event.getEventType().equals(KeyEvent.KEY_PRESSED)) {
			pressedKeys.add(event.getCode());
		} else if (event.getEventType().equals(KeyEvent.KEY_RELEASED)) {
			pressedKeys.remove(event.getCode());
		}
		//this.getBus().post(event);
		notify(listener -> listener.handleInputEvent(KeyToDirection()));
	}
		
	private Point2D KeyToDirection() {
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
	
	private void notify(final Consumer<ComandableEntity> notification) {
		listener.ifPresent(notification::accept);
	}

}