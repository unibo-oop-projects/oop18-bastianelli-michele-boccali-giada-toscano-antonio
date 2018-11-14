package model;


import enumerators.EntityType;
import enumerators.PlatformSize;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.physics.BodyBuilderImpl;

/**
 *
 */
public class SimplePlatformModel extends EntityModel {
	
	private static PlatformSize platformSize;
	private final static float restitution = 1;
	
	public SimplePlatformModel(Point2D position, PlatformSize platformSize) {	
		super(EntityType.PLATFORM, platformSize.getSize(), 
				BodyBuilderImpl.getInstance()
				.size(platformSize.getSize())
				.position(position)
				.allowedToSleep(true)
				.moveable(false)
				.restitution(restitution)
				.build());
		this.setImageName("brick.png");
		SimplePlatformModel.platformSize = platformSize;
	} 
	
	public PlatformSize getPlatformSize() {
		return platformSize;
	}
	
}
