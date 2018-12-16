package test;

import static org.junit.Assert.assertSame;

import org.junit.Test;

import common.SceneEventBusConnection;
import controller.GameControllerImpl;
import controller.menu.MainControllerImpl;

/**
 * 
 *
 */
public class EventBusTest {

    /**
     * 
     */
    @Test
    public void checkRegistration() {
        final SceneEventBusConnection c = new MainControllerImpl(null);
        assertSame("Not the same bus", GameControllerImpl.getInstance().getBus(), 
                c.getBus());
    }
}
