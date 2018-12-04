package model.components;

import model.entities.EntityModel;

public abstract class AbstractComponent implements Component {

	private EntityModel owner;
	
	public AbstractComponent(EntityModel owner) {
		this.owner = owner;
	}
	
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

}
