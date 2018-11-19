package controller;

import java.util.Iterator;

import enumerators.Level;
import enumerators.PlatformType;
import javafx.geometry.Dimension2D;
import model.GameModel;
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
		GameView.getInstance();
		screenDimension = new Dimension2D(GameView.getRoot().getScene().getWidth(), GameView.getRoot().getScene().getHeight());
		GameModel.getInstance();
		
	}
	
	public void tick() {
		GameController.getInstance();
		if (GameController.getPlayer().getPhysicPosition().getY() > (screenDimension.getHeight() / 2)) {
			//---
		}
		GameView.getInstance();
		/*check if the threshold has been passed*/
		if (((int) GameView.getCamera().getCameraPosition().getY() / (int) GENERATION_THRESHOLD ) > GameController.getStep()) {
			double threshold = 0.0;
			/*generate platform until the threshold is reached.*/
			while (threshold < GENERATION_THRESHOLD) {
				topPlatform = new Platform(PlatformType.SMALL);
				threshold += 50.0; //temp
			}
		}
		/*remove platforms out of the screen*/
		Iterator<Platform> iterator = GameModel.getPlatformSet().iterator();
		while (iterator.hasNext()) {
			Platform platform  = iterator.next();
			if (platform.getModel().getPhysicPosition().getY() < GameController.getPlayer().getPhysicPosition().getY()) {
				
			}
		}
		
	}
	
	public void init() {
		//generate the initial platforms
	}
	
	public Platform getTopPlatform() {
		return topPlatform;
	}
}
