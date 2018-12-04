
package model.entities;

import enumerators.EntityType;
import enumerators.Type;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.components.Component;
import model.components.ComponentSetImpl;
import model.components.UpdableComponent;
import model.physics.PhysicEntity;

/**
 *	Represents an abstract implementation of the base interface {@link EntityModel}.
 */
public abstract class AbstractEntityModel implements EntityModel {
	
	private EntityType entityType;
	private Type specificType;
	private String imageName;
	private PhysicEntity physicEntity;
	private ComponentSetImpl<Component> myComponents;
	
	
//	public AbstractEntityModel(EntityType entityType, PhysicEntity physicEntity, String imageName) {
//		this.physicEntity = physicEntity;
//		this.entityType = entityType;
//		this.imageName = imageName;
//		this.myComponents = new ComponentSetImpl<>();
//	}
	
	public AbstractEntityModel(EntityType entityType, Type type, PhysicEntity physicEntity) {
		this.physicEntity = physicEntity;
		this.entityType = entityType;
		this.specificType = type;
		this.myComponents = new ComponentSetImpl<>();
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public String getImageName() {
		return specificType.getImageName();
	}
	
	public EntityType getEntityType() {
		return entityType;
	}
	
	public Type getSpecificType() {
		return specificType;
	}
	
	public PhysicEntity getPhysicEntity() {
		return physicEntity;
	}
	
	public Point2D getPhysicPosition() {
		return physicEntity.getPosition();
	}

	public Dimension2D getDimension() {
		return physicEntity.getDimension();
	}

	public void add(Component component) {
		myComponents.add(component);
	}
	
	public <C extends Component> C getComponent(Class<C> component) {
		return myComponents.getComponent(component);
	}

	public void update() {
		myComponents.stream()
			.forEach(c -> {
				if(c instanceof UpdableComponent) {
					((UpdableComponent) c).update();
				}
			});
	}

}
