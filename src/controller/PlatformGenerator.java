package controller;

import java.util.Iterator;

import common.Log;
import controller.entities.Platform;
import enumerators.Level;
import enumerators.PlatformType;
import javafx.geometry.Dimension2D;
import view.GameView;

/**
 * Generates platforms based on player height and difficulty level
 */
public class PlatformGenerator {
	
	private static final double GENERATION_THRESHOLD = 200.0;
	private Dimension2D screenDimension;
	
	private Platform topPlatform;
	
	/**
	 * Generates platforms based on level
	 * @param level to generate
	 */
	public PlatformGenerator(Level level) {
		screenDimension = new Dimension2D(GameView.getInstance().getRoot().getScene().getWidth(), GameView.getInstance().getRoot().getScene().getHeight());
		
	}
	
	public void tick() {
		
		/*check if the threshold has been passed*/
		if (((int) GameView.getInstance().getCamera().getCameraPosition().getY() / (int) GENERATION_THRESHOLD ) > GameController.getInstance().getStep()) {
			double threshold = 0.0;
			/*generate platform until the threshold is reached.*/
			
			while (threshold < GENERATION_THRESHOLD) {
				
				topPlatform = new Platform(PlatformType.NORMAL);
				threshold += 50.0; //temp
			}
		}
		/*remove platforms out of the screen*/
		Iterator<Platform> iterator = GameController.getInstance().getLevelEntities().getPlatformSet().iterator();
		while (iterator.hasNext()) {
			Platform platform = iterator.next();
			if (platform.getModel().getPhysicPosition().getY() < GameController.getInstance().getLevelEntities().getPlayer().getPhysicPosition().getY()) {
				//remove
			}
		}
		
	}
	
	public void initLevel() {
		//generate the initial platforms
	}
	
	public Platform getTopPlatform() {
		return topPlatform;
	}
}
