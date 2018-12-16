package factories;

import java.util.Map;
import java.util.function.Supplier;

import controller.GameControllerImpl;
import enumerators.SpecificType;
import model.entities.EntityModel;
import view.GameView;
import view.entities.EntityView;
import view.entities.EntityViewImpl;

/**
 * Abstract base factory. This should not be instantiated.
 */
abstract class GenericFactory<K extends SpecificType, V extends EntityModel> {

    protected V createEntityModel(final K type, final Map<K, Supplier<V>> map) {
        if (map.containsKey(type)) {
            return (V) map.get(type).get();
        } else {
            throw new IllegalArgumentException("Character not found: " + type.toString());
        }
    }

    /**
     * @param eModel the {@link EntityModel} of the entity to create
     * @return the entity view
     */
    protected static EntityView createView(final EntityModel eModel) {
        final GameView gView = GameControllerImpl.getInstance().getGameView();
        final EntityView view = new EntityViewImpl(eModel, eModel.getSpecificType(), gView);
        view.fitViewToDimension(false);
        return view;
    }

    /**
     * Throw an exception for a bad entity character.
     * 
     * @param msg
     */
    protected static void throwErrorBadCharacter(final String msg) {
        throw new IllegalArgumentException("Character not found: " + msg);
    }

    /**
     * Throw an exception for a bad Class type.
     * 
     * @param msg
     */
    protected static void throwErrorBadClass(final Class<?> type) {
        throw new IllegalArgumentException("Class type not valid: " + type.toString());
    }
}
