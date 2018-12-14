/**
 * 
 */
package test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.junit.Before;
import org.junit.Test;

import com.google.common.collect.Iterators;

import common.CommonStrings;
import common.Log;
import controller.GameControllerImpl;
import controller.entities.Coin;
import controller.entities.Enemy;
import controller.menu.Controller;
import enumerators.Level;
import enumerators.PlayerCharacter;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.stage.Stage;
import main.JumpManiaApp;
import model.GameModel;

/**
 *
 */
public class GeneratorTest {

    /**
     * 
     * @throws java.lang.Exception - exception
     */
    @Before
    public void setUp() throws Exception {
        Thread thread = new Thread(new Runnable() {

            @Override
            public void run() {
                new JFXPanel(); // Initializes the JavaFx Platform
                Platform.runLater(new Runnable() {

                    @Override
                    public void run() {
                        try {
                            new JumpManiaApp().start(new Stage());
                        } catch (Exception e) {
                            e.printStackTrace();
                        } 

                    }
                });
            }
        });
        thread.start();
        GameControllerImpl.getInstance().initNewGame(PlayerCharacter.BIRD, Optional.of(Level.LEVEL_1));

    }

    /**
     * Tests if the GameController and the GameModel are not null.
     */
    @Test
    public void testNotNull() {
        assertNotNull(GameControllerImpl.getInstance());
        assertNotNull(GameControllerImpl.getInstance().getGameModel());
    }

    /**
     * Tests if the generated entities aren't out of bound.
     */
    @Test
    public void testScreenPosition() {
        Iterator<controller.entities.Platform> pIterator = GameControllerImpl.getInstance().getGameModel().getPlatformSet().iterator();
        while (pIterator.hasNext()) {
            controller.entities.Platform platform = pIterator.next();
            assertTrue(platform.getViewPosition().x >= 0);
            assertTrue(platform.getViewPosition().x < CommonStrings.WINDOW_WIDTH);
        }
    }

    /**
     * Tests if enemies are generated on the same platform as a coin or the other way around.
     */
    @Test
    public void testGenerationOnSamePlatform() {
        Iterator<Enemy> eIterator = GameControllerImpl.getInstance().getGameModel().getEnemiesSet().iterator();
        while (eIterator.hasNext()) {
            Enemy enemy = eIterator.next();
            Iterator<Coin> cIterator = GameControllerImpl.getInstance().getGameModel().getCoinSet().iterator();
            while (cIterator.hasNext()) {
                Coin coin = cIterator.next();
                assertNotEquals(coin.getPhysicPosition().x, enemy.getPhysicPosition().x);
            }
        }
    }
}
