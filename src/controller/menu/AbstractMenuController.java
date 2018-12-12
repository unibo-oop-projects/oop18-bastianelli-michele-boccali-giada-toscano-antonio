package controller.menu;

import common.SceneEventBusConnection;

/**
 * Create an abstract controller connected on the main EventBus.
 * This controller extends SceneEventBusConnection
 */
public abstract class AbstractMenuController extends SceneEventBusConnection implements Controller {

    /**
     * ControllerImpl constructor. Call SceneEventBusConnection constructor
     */
    protected AbstractMenuController() {
        super();
    }
}
