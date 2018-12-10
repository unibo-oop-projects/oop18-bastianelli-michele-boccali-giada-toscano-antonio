package controller;

import java.util.Random;
import java.util.Set;

import org.jbox2d.common.Vec2;

import common.CommonStrings;
import common.Log;
import controller.entities.Platform;
import enumerators.Level;
import enumerators.PlatformType;
import factories.AbstractFactory;
import javafx.geometry.Point2D;
import utils.Box2DUtils;

/**
 * Generates platforms based on player height and difficulty level.
 */
public class PlatformGenerator {

    private static final int MAX_PLATFORMS = 20;
    private static final double PLATFORM_SPACING = 100.0;
    private static final double DELTA_HEIGHT = 250.0;
    private static final Random RANDOM = new Random();

    private PlatformType platformType = PlatformType.SIMPLE;
    private Level level;

    /**
     * Generates platforms based on level.
     * 
     * @param level to generate
     */
    public PlatformGenerator(final Level level) {
        this.level = level;
    }

    /**
     * Checks if new platforms are needed, and in that case it generates some.
     */
    public void update() {
        final Set<Platform> platforms = GameController.getInstance().getGameModel().getPlatformSet();
        if (platforms.size() < MAX_PLATFORMS) {
            final Point2D position = calculatePlatformPosition();
            Platform newPlatform = AbstractFactory.createPlatform(platformType, Box2DUtils.pointToVec(position));
            GameController.getInstance().getGameModel().addEntityToMap(newPlatform, newPlatform.getBody());
            GameController.getInstance().getGameModel().setTopPlatform(newPlatform);
            Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
        }
    }

    /**
     * Generates the starting platforms.
     */
    public void initLevel() {
        double fill = 0;
        // stub platform to get height
        double platformHeight = AbstractFactory
                .createPlatform(platformType, new Vec2(CommonStrings.WINDOW_HEIGHT, CommonStrings.WINDOW_WIDTH))
                .getDimension().y;

        while (fill < CommonStrings.WINDOW_WIDTH) {
                        //final Point2D position = new Point2D(fill, CommonStrings.WINDOW_HEIGHT - platformHeight);
                        final Point2D position = new Point2D(fill, GameController.getInstance().getGameView().getViewDimension().getHeight() - 100);
                        //Log.add(position.getX() + " " + position.getY());
                        Platform newPlatform = AbstractFactory.createPlatform(platformType, Box2DUtils.pointToVec(position));
                        GameController.getInstance().getGameModel().addEntityToMap(newPlatform, newPlatform.getBody());
                        GameController.getInstance().getGameModel().setTopPlatform(newPlatform);
                        //Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
                        fill += newPlatform.getDimension().x;
                }
                //Platform centerPlatform = AbstractFactory.createPlatform(platformType, new Vec2((float) GameController.getInstance().getGameView().getViewDimension().getWidth() / 2, (float) (DELTA_HEIGHT - PLATFORM_SPACING)));
                //Log.add(centerPlatform.getViewPosition() + "");
                //GameController.getInstance().getGameModel().setTopPlatform(centerPlatform);
                while (GameController.getInstance().getGameModel().getPlatformSet().size() < MAX_PLATFORMS) {
                        final Point2D position = calculatePlatformPosition();
                        Platform newPlatform = AbstractFactory.createPlatform(platformType, Box2DUtils.pointToVec(position));
                        GameController.getInstance().getGameModel().addEntityToMap(newPlatform, newPlatform.getBody());
                        GameController.getInstance().getGameModel().setTopPlatform(newPlatform);
                        //Log.add("Platforms: " + GameController.getInstance().getGameModel().getPlatformSet().size());
                }
        }
        
        
private Point2D calculatePlatformPosition() {

        final double maxHeight = GameController.getInstance().getGameModel().getMaxHeight();
        final double levelDifficulty = level.getDifficulty();
        final double heightFactor = (maxHeight * levelDifficulty) / GameController.VICTORY_HEIGHT;
        Log.add("hf" + heightFactor + "");
        final Platform topPlatform = GameController.getInstance().getGameModel().getTopPlatform();

        double spacing = PLATFORM_SPACING * (1 + heightFactor);

        /*
         * jumping should not be impossible, max spacing is set to maximum jump height -
         * maximum platform height
         */

        // temp
        if (spacing > DELTA_HEIGHT - PLATFORM_SPACING) {
            spacing = DELTA_HEIGHT - PLATFORM_SPACING;
        }

        /* x + y must not be greater than the maximum jump */
        /* get random y */
        final double rnd = RANDOM.nextDouble();

        final double xDistanceFactor = 0.50 + rnd * (1.50 - 0.50);
        double platformX = topPlatform.getViewPosition().x * xDistanceFactor * levelDifficulty;
        //Log.add("px " + platformX);
        //Log.add(GameController.getInstance().getGameView().getViewDimension().getWidth() + " w");
        final double screenWidth = GameController.getInstance().getGameView().getViewDimension().getWidth();
        if (platformX > (screenWidth - topPlatform.getDimension().x)) {
            double deviation;
            deviation = platformX > screenWidth ? platformX - screenWidth - topPlatform.getDimension().x : platformX - topPlatform.getDimension().x;
            //Log.add("dev = " + deviation);
            platformX -= deviation;
            //Log.add("newx = " + platformX);
        }
        if (platformX < 0) {
            platformX = 0;
        }

        final double platformY = topPlatform.getPhysicPosition().y - spacing;


        final Point2D generatedPlatform = new Point2D(platformX, platformY);
        if (generatedPlatform.distance(Box2DUtils.vecToPoint(topPlatform.getPhysicPosition())) > DELTA_HEIGHT) {
            // TODO: check max distance
        }
        return generatedPlatform;
    }

}
