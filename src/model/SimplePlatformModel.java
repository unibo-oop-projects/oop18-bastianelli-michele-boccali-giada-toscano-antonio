package model;


import enumerators.EntityType;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.physics.BodyBuilderImpl;

/**
 *
 */
public class SimplePlatformModel extends EntityModel {
	
	private final static Dimension2D defaultPlatformDimension = new Dimension2D(70, 20);
	private final static float restitution = 1;
	
	public SimplePlatformModel(Point2D position) {
		super(EntityType.PLATFORM, defaultPlatformDimension, 
				BodyBuilderImpl.getInstance()
				.size(defaultPlatformDimension)
				.position(position)
				.allowedToSleep(true)
				.moveable(false)
				.restitution(restitution)
				.build());
		this.setImageName("brick.png");
	} 
	
}
