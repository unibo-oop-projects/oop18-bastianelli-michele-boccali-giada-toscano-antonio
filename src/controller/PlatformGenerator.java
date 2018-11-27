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
	private static final int MAX_PLATFORMS = 15;
	
	private Platform topPlatform;
	
	/**
	 * Generates platforms based on level
	 * @param level to generate
	 */
	public PlatformGenerator(Level level) {
		this.initLevel();
	}
	
	public void tick() {
		
		/*check if new platforms are needed
		
		if (GameController.getInstance().getGameModel().getPlatformSet().size() < MAX_PLATFORMS) {
			Log.add(GameController.getInstance().getGameModel().getPlatformSet().size() + "");
			topPlatform = new Platform(PlatformType.NORMAL);
			
			if (GameController.getInstance().getGameModel().getPlatformSet().add(topPlatform)) {
				Log.add("true");
			} else {
				Log.add("false");
			};
		}
		/*remove platforms out of the screen
		Iterator<Platform> iterator = GameController.getInstance().getGameModel().getPlatformSet().iterator();
		while (iterator.hasNext()) {
			Platform platform = iterator.next();
			if (platform.getPhysicPosition().getY() < GameController.getInstance().getGameModel().getPlayer().getPhysicPosition().getY()) {
				//platform.getView().hide();
				GameController.getInstance().getGameModel().getPlatformSet().remove(platform);
			}
		}
		*/
	}
	
	public void initLevel() {
		//generate the initial platforms
		for (int i=0; i<10; i++) {
			topPlatform = new Platform(PlatformType.NORMAL);
		}
	}
	
	public Platform getTopPlatform() {
		return topPlatform;
	}
}
