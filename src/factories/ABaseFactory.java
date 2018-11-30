package factories;

import controller.entities.Entity;
import enumerators.Type;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import view.entities.EntityView;
import view.entities.EntityViewImpl;

/**
 *	Abstract base factory
 */
abstract class ABaseFactory {

	abstract protected Entity createEntity(Type type, Point2D position);
	
	abstract protected EntityModel createModel(Type type, Point2D position);
	
	protected EntityView createView(EntityModel eModel) {
		final EntityView view = new EntityViewImpl(eModel);
		view.fitViewToDimension(true);
		return view;
	}
	
	/**
	 * Throw an exception for a bad entity character
	 * @param msg
	 */
	protected void throwErrorBadCharacter(String msg) {
		throw new IllegalArgumentException("Character not found: " + msg);
	}
	
	
	/**
	 * Throw an exception for a bad Class type
	 * @param msg
	 */
	protected void throwErrorBadClass(String msg) {
		throw new IllegalArgumentException("Class type not valid: " + msg);
	}
}
