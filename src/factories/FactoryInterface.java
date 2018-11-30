package factories;

import controller.entities.Entity;
import enumerators.Type;
import javafx.geometry.Point2D;
import model.entities.EntityModel;
import view.entities.EntityView;

/**
 *	Base interface to create factory.
 *	A factory class should create an {@link Entity} that contain
 *	{@link EntityModel} and {@link EntityView}
 */
interface FactoryInterface {

	Entity createEntity(Type type, Point2D position);
	
	EntityModel createModel(Type type, Point2D position);
	
	EntityView createView(EntityModel eModel);
	
}
