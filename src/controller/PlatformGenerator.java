package controller;

import java.util.Iterator;

import common.CommonStrings;
import common.Log;
import controller.entities.Platform;
import enumerators.Level;
import enumerators.PlatformType;

/**
 * Generates platforms based on player height and difficulty level
 */
public class PlatformGenerator {
	
	private static final double GENERATION_THRESHOLD = 200.0;
	private static final int MAX_PLATFORMS = 1000;
	
	private Platform topPlatform;
	
	/**
	 * Generates platforms based on level
	 * @param level to generate
	 */
	public PlatformGenerator(Level level) {
		this.initLevel();
	}
	
	/**
	 * Checks if new platforms are needed, and in that case it generates some. 
	 */
	public void update() {
		//check if new platforms are needed
		if (GameController.getInstance().getGameModel().getPlatformSet().size() < MAX_PLATFORMS) {
			topPlatform = new Platform(PlatformType.NORMAL);			
			GameController.getInstance().getGameModel().getPlatformSet().add(topPlatform);
			Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());

		}
	}
	
	/**
	 * Generates the starting platforms
	 */
	public final void initLevel() {
		for (int i=0; i<10; i++) {
			topPlatform = new Platform(PlatformType.NORMAL);
			GameController.getInstance().getGameModel().getPlatformSet().add(topPlatform); 
			Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
		}
	}
	
	/**
	 * Returns the highest platform in the scenary
	 * @return platform
	 */
	public Platform getTopPlatform() {
		return topPlatform;
	}
}
