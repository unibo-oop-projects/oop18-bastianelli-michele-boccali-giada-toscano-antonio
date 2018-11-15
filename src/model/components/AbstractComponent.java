package model.components;

import model.EntityModel;

public abstract class AbstractComponent implements IComponent {

	private EntityModel owner;
	
	@Override
	public void setOwner(EntityModel owner) {
		this.owner = owner;
	}

	@Override
	public void removeOwner() {
		this.owner = null;
	}
	
	@Override
	public EntityModel getOwner() {
		return this.owner;
	}

	public abstract void update();

}
