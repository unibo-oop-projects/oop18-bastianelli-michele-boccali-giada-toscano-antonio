package controller;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

import common.events.InputListener;
import enumerators.MovementDirection;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class KeyboardInputManager {
	
	private Optional<InputListener> listener = Optional.empty();
	private Set<KeyCode> pressedKeys = new HashSet<>();
	private KeyCode leftKey = KeyCode.A;
	private KeyCode rightKey = KeyCode.D;
	
	public KeyboardInputManager(Scene scene, InputListener listener) {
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
			notify(listener -> listener.handleMoveEvent(MovementDirection.LEFT));
		} 
		if (pressedKeys.contains(rightKey)) {
			notify(listener -> listener.handleMoveEvent(MovementDirection.RIGHT));
			}

	}
	
	public void setKeys(KeyCode leftButton, KeyCode rightButton) {
		this.leftKey = leftButton;
		this.rightKey = rightButton;
	}
	
	private void notify(final Consumer<InputListener> notification) {
		listener.ifPresent(notification::accept);
	}

}
