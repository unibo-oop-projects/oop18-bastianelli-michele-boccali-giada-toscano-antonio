package model.components;

import controller.entities.Entity;

/**
 * Represents an attack damage to be applied on others entities.
 */
public interface Attack extends Component {

    /**
     * Apply a damage to the given entity only if it contains a {@link Life}
     * component
     * 
     * @param entity the entity on which to apply the damage
     */
    void applyDamage(Entity entity);
}
