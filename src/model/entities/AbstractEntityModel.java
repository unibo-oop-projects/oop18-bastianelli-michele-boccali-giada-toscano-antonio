
package model.entities;

import enumerators.EntityType;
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
	private String imageName;
	private PhysicEntity physicEntity;
	private ComponentSetImpl<Component> myComponents;
	
	/**
	 * No image constructor. Please use the equivalent constructor with the image name field
	 * @param entityType
	 * @param physicEntity
	 */
	@Deprecated
	public AbstractEntityModel(EntityType entityType, PhysicEntity physicEntity) {
		this.physicEntity = physicEntity;
		this.entityType = entityType;
		this.imageName = "";
		this.myComponents = new ComponentSetImpl<>();
	}
	
	public AbstractEntityModel(EntityType entityType, PhysicEntity physicEntity, String imageName) {
		this.physicEntity = physicEntity;
		this.entityType = entityType;
		this.imageName = imageName;
		this.myComponents = new ComponentSetImpl<>();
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
	public Point2D getPhysicPosition() {
		return physicEntity.getPosition();
	}

	@Override
	public Dimension2D getDimension() {
		return physicEntity.getDimension();
	}

	public void add(Component component) {
		myComponents.add(component);
	}
	
	@Override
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
