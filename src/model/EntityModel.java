package model;

import org.jbox2d.dynamics.Body;

import enumerators.EntityType;
import javafx.geometry.Dimension2D;
import model.physics.PhysicEntityImpl;

public abstract class EntityModel extends PhysicEntityImpl {
	
	private EntityType entityType;
	private String imageName;
	
	public EntityModel(EntityType entityType, Dimension2D dimension, Body body) {
		super(body, dimension);
		this.entityType = entityType;
		this.imageName = "";
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public String getImageName() {
		return imageName;
	}
	
	public EntityType getEntityType() {
		return this.entityType;
	}
	
}
