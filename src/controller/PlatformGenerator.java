package controller;

import java.util.concurrent.ConcurrentLinkedQueue;

import enumerators.Level;
import enumerators.PlatformType;
import javafx.geometry.Dimension2D;
import model.PlatformModel;
import model.factories.AbstractFactory;
import view.GameView;

/**
 * Generates platforms based on player height and difficulty level
 */
public class PlatformGenerator {
	
	private static ConcurrentLinkedQueue<PlatformModel> platformQueue;
	private static final double GENERATION_THRESHOLD = 200.0;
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
				PlatformModel topPlatform = AbstractFactory.createPlatform(PlatformType.SMALL, platformQueue, screenDimension, step);
				platformQueue.add(topPlatform);
				
				/*
				 * problema con spacing
				 */
				threshold += spacing;
			}
			step++;
		}
		/*remove platforms out of the screen*/
		if (platformQueue.peek().getPosition().getY() < GameController.getPlayer().getPosition().getY()) {
			
		}
		
	}
	
	public static ConcurrentLinkedQueue<PlatformModel> getPlatformQueue(){
		return platformQueue;
	}
}
