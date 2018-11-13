
package model;

import enumerators.EntityType;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.components.ComponentSet;
import model.components.IComponent;
import model.physics.PhysicEntity;

public abstract class AbstractEntityModel implements EntityModel {
	
	private EntityType entityType;
	private String imageName;
	private PhysicEntity physicEntity;
	private ComponentSet<IComponent> myComponents;
	
	public AbstractEntityModel(EntityType entityType, PhysicEntity PhysicEntity) {
		this.physicEntity = PhysicEntity;
		this.entityType = entityType;
		this.imageName = "";
		myComponents = new ComponentSet<>();
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public String getImageName() {
		return imageName;
	}
	
	public EntityType getEntityType() {
		return entityType;
	}
	
	@Override
	public PhysicEntity getPhysicEntity() {
		return physicEntity;
	}
	
	@Override
	public Point2D getPosition() {
		return physicEntity.getPosition();
	}

	@Override
	public Dimension2D getDimension() {
		return physicEntity.getDimension();
	}

	public void add(IComponent component) {
		myComponents.add(component);
	}
	
	@Override
	public <C extends IComponent> C getComponent(Class<C> component) {
		return myComponents.getComponent(component);
	}

	public void update() {
		myComponents.forEach(c -> c.update());
	}

}
