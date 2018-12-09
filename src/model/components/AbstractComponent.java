package model.components;

import model.entities.EntityModel;

public abstract class AbstractComponent implements AdvancedComponent {

    private EntityModel owner;

    public AbstractComponent(final EntityModel owner) {
        this.owner = owner;
    }

    @Override
    public final void setOwner(final EntityModel owner) {
        this.owner = owner;
    }

    @Override
    public final void removeOwner() {
        this.owner = null;
    }

    @Override
    public final EntityModel getOwner() {
        return this.owner;
    }

}
