package model;

import org.jbox2d.dynamics.Body;

import enumerators.EntityType;
import javafx.geometry.Dimension2D;


/**
 *	This abstract class represents a bot's model that can move without an input from the player.
 *	A "bot" is an autonomous entity that can move without an input at each world step.
 */
public abstract class AbstractBotModel extends EntityModel {

	public AbstractBotModel(EntityType entityType, Dimension2D dimension, Body body) {
		super(entityType, dimension, body);
	}
	
	abstract void moveOnUpdate();
}
