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
	private static final int MIN_PLATFORMS = 15;
	private Dimension2D screenDimension;
	
	private Platform topPlatform;
	
	/**
	 * Generates platforms based on level
	 * @param level to generate
	 */
	public PlatformGenerator(Level level) {
		this.screenDimension = GameView.getInstance().getScreenDimension();
	}
	
	public void tick() {
		Log.add("zzzzzz");
		/*check if the threshold has been passed*/
		//if (((int) GameView.getInstance().getCameraPosition().getY() / (int) GENERATION_THRESHOLD ) > GameController.getInstance().getStep()) {
			while (GameController.getInstance().getGameModel().getPlatformSet().size() < MIN_PLATFORMS) {
				topPlatform = new Platform(PlatformType.NORMAL);
				GameController.getInstance().getGameModel().getPlatformSet().add(topPlatform);
			}
		//}
		/*remove platforms out of the screen*/
		Iterator<Platform> iterator = GameController.getInstance().getGameModel().getPlatformSet().iterator();
		while (iterator.hasNext()) {
			Platform platform = iterator.next();
			if (platform.getPhysicPosition().getY() < GameController.getInstance().getGameModel().getPlayer().getPhysicPosition().getY()) {
				//platform.getView().hide();
				GameController.getInstance().getGameModel().getPlatformSet().remove(platform);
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
