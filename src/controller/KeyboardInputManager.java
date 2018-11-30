package controller;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

import common.events.InputEvent;
import controller.entities.ComandableEntity;
import enumerators.MovementDirection;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyboardInputManager {
	
	private Optional<ComandableEntity> listener = Optional.empty();
	private Set<KeyCode> pressedKeys = new HashSet<>();
	private KeyCode leftKey = KeyCode.A;
	private KeyCode rightKey = KeyCode.D;
	private int counter = 0;
	private MovementDirection prevDirection;
	
	public KeyboardInputManager(Scene scene, ComandableEntity listener) {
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
		createEvent();
	}
	
	private void createEvent() {
		if (pressedKeys.contains(leftKey)) {
//			if(prevDirection == MovementDirection.LEFT) {
//				counter
//			}
			notify(listener -> listener.handleInputEvent(new InputEvent(counter, MovementDirection.LEFT)));
		} 
		if (pressedKeys.contains(rightKey)) {
			notify(listener -> listener.handleInputEvent(new InputEvent(counter, MovementDirection.RIGHT)));
		}

	}
	
	public void setKeys(KeyCode leftButton, KeyCode rightButton) {
		this.leftKey = leftButton;
		this.rightKey = rightButton;
	}
	
	private void notify(final Consumer<ComandableEntity> notification) {
		listener.ifPresent(notification::accept);
	}

}
