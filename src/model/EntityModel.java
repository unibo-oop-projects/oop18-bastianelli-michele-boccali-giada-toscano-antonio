package model;

import enumerators.EntityType;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.components.IComponent;
import model.physics.PhysicEntity;

public interface EntityModel {
	
	public EntityType getEntityType();
	
	public void setImageName(String imageName);

	public String getImageName();
	
	public PhysicEntity getPhysicEntity();

	public void add(IComponent component);
	
	public <C extends IComponent> C getComponent(Class<C> component);
	
	public void update();

	public Point2D getPosition();
	
	public Dimension2D getDimension();
}
