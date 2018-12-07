package controller;

import java.util.Optional;

import org.jbox2d.dynamics.Body;

import common.events.MsgEvent;
import controller.entities.Entity;
import controller.entities.Platform;
import controller.menu.Controller;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.collections.ObservableList;
import javafx.geometry.Dimension2D;
import javafx.scene.Node;
import javafx.scene.Scene;
import model.GameModel;

public interface GameControllerInterface extends Controller {

	/**
	 * Initiates the controller.
	 * @param current player Character
	 * @param selected level
	 */
	void initNewGame(PlayerCharacter playerCharacter, Optional<Level> optionalLevel);

	/**
	 * Resumes (or starts) the game when paused and listens for input.
	 */
	void resumeGame();

	/**
	 * Pauses the game and stops listening for input.
	 */
	void pauseGame();

	/**
	 * Does a game tick, updates model, platform generator, and manages events.
	 */
	void tick();

	/**
	 * Add an entity to the collection
	 * @param entity
	 * @param body
	 */
	void addEntityToCollection(Entity entity, Body body);

	void addPlatformToCollection(Platform platform);

	/**
	 * Returns the current step
	 * @return current step.
	 */
	int getStep();

	/**
	 * Returns the game model, that is all the entities and the world.
	 * @return game model
	 */
	GameModel getGameModel();

	/**
	 * Returns the actual level
	 * @return the actual level
	 */
	Level getLevel();

	/**
	 * Sets the level
	 * @param level
	 */
	void setLevel(Level level);

	/**
	 * Returns the game scene.
	 * @return the game scene
	 */
	Scene getScene();

	Dimension2D getViewDimension();

	/**
	 * Returns the children of the root of the scene
	 * @return the ObservableList of the root nodes.
	 */
	ObservableList<Node> getViewNodes();

	void sendMsgEvent(MsgEvent event);

	void stopGame();

}