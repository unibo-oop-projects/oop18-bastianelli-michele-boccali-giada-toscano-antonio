
package model.entities;

import org.jbox2d.common.Vec2;

import enumerators.EntityType;
import enumerators.Type;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.components.Component;
import model.components.ComponentSetImpl;
import model.components.UpdableComponent;
import model.physics.Box2DUtils;
import model.physics.PhysicEntity;

/**
 * Represents an abstract implementation of the base interface {@link EntityModel}.
 */
public abstract class AbstractEntityModel implements EntityModel {

	private EntityType entityType;
	private Type specificType;
	private PhysicEntity physicEntity;
	private ComponentSetImpl<Component> myComponents;
	
	public AbstractEntityModel(final EntityType entityType, final Type type, final PhysicEntity physicEntity) {
		this.physicEntity = physicEntity;
		this.entityType = entityType;
		this.specificType = type;
		this.myComponents = new ComponentSetImpl<>();
	}
	
	@Override
	public final EntityType getEntityType() {
		return entityType;
	}
	
	@Override
	public final Type getSpecificType() {
		return specificType;
	}
	
	@Override
	public final PhysicEntity getPhysicEntity() {
		return physicEntity;
	}
	
	@Override
	public final Point2D getPhysicPosition() {
		return physicEntity.getPosition();
	}
	
	@Override
	public final Dimension2D getDimension() {
		return physicEntity.getDimension();
	}
	
	@Override
	public final void add(final Component component) {
		myComponents.add(component);
	}
	
	@Override
	public final <C extends Component> C getComponent(final Class<C> component) {
		myComponents.stream().forEach(System.out::println);
		return myComponents.getComponent(component);
	}

	@Override
	public final <C extends Component> boolean contain(final Class<C> component) {
		return myComponents.isPresent(component);
	}

	@Override
	public final void update() {
//		myComponents.stream()
//			.forEach(c -> {
//				if(c instanceof UpdableComponent) {
//					((UpdableComponent) c).update();
//				}
//			});
		myComponents
			.stream()
			.filter(c -> (c instanceof UpdableComponent))
			.map(UpdableComponent.class::cast)
			.forEach(c -> update());
	}
	
	@Override
	public final float getTopSide() {
		return (float) physicEntity.getPosition().getY();
	}

	@Override
	public final float getLeftSide() {
		return (float) physicEntity.getPosition().getX();
	}

	@Override
	public final float getBottomSide() {
		return (float) (physicEntity.getPosition().getY() + physicEntity.getDimension().getHeight());
	}

	@Override
	public final float getRightSide() {
		return (float) (physicEntity.getPosition().getX() + physicEntity.getDimension().getWidth());
	}

	@Override
	public final Vec2 getCenter() {
		final float halfH = (float) physicEntity.getDimension().getHeight() / 2;
		final float halfW = (float) physicEntity.getDimension().getWidth() / 2;
		return Box2DUtils.pointToVec(getPhysicPosition().add(halfW, halfH));
	}

}
