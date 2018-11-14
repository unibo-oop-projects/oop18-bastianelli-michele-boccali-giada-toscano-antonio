package controller;

import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.logging.Logger;

import enumerators.Level;
import enumerators.PlatformSize;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import model.SimplePlatformModel;
import view.GameView;

/**
 * Generates platforms based on player height and difficulty level
 */
public class PlatformGenerator {
	
	private static ConcurrentLinkedQueue<SimplePlatformModel> platformQueue;
	private static SimplePlatformModel topPlatform;
	
	private static final double GENERATION_THRESHOLD = 200.0;
	private static final double PLATFORM_SPACING = 20.0;
	private static final double MAX_JUMP = 50.0;
	private static final Random random = new Random();
	private static Dimension2D screenDimension;
	private int step = 0;
	
	/**
	 * Generates platforms based on level
	 * @param level to generate
	 */
	public PlatformGenerator(Level level) {
		platformQueue = new ConcurrentLinkedQueue<>();
		GameView.getInstance();
		screenDimension = new Dimension2D(GameView.getRoot().getScene().getWidth(), GameView.getRoot().getScene().getHeight());
		
		
	}
	
	public void tick() {
		GameController.getInstance();
		if (GameController.getPlayer().getPosition().getY() > 50) {
			//---
		}
		/*check if the threshold has been passed*/
		if (((int) GameView.getInstance().getCamera().getCameraPosition().getY() / (int) GENERATION_THRESHOLD ) > step) {
			double threshold = 0.0;
			/*generate platform until the threshold is reached.*/
			while (threshold < GENERATION_THRESHOLD) {
	 			/*platform spacing is multiplied by 1,step.*/
				double spacing = PLATFORM_SPACING * (1 + ((double) step / 10));
				
				/*jumping should not be impossible, max spacing is set to maximum jump height - maximum platform height*/
				double maxPlatformSize = PlatformSize.BIG.getSize().getHeight();
				if (spacing > MAX_JUMP - maxPlatformSize) {
					spacing = MAX_JUMP - maxPlatformSize;
				}
				
				/*get random y*/
				double platformX = random.nextGaussian() * (screenDimension.getWidth() - PlatformSize.BIG.getSize().getWidth());
				double platformY = topPlatform.getPosition().getY() + spacing;
				
				Point2D platformPosition = new Point2D(platformX, platformY);
				
				topPlatform = new SimplePlatformModel(platformPosition, PlatformSize.BIG);
				platformQueue.add(topPlatform);
				
				threshold += spacing;
				
				
			}
			step++;
		}
		/*remove platforms out of the screen*/
		if (platformQueue.peek().getPosition().getY() < GameController.getPlayer().getPosition().getY()) {
			
		}
		
	}
	
	public static ConcurrentLinkedQueue<SimplePlatformModel> getPlatformQueue(){
		return platformQueue;
	}
}
