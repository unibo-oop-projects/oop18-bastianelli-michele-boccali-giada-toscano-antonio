package controller.menu;

import common.SceneEventBusConnection;
import model.user.CurrentUser;
import model.user.UserModel;

/**
 * Create an abstract controller connected on the main EventBus.
 * This controller extends SceneEventBusConnection
 */
public abstract class AbstractMenuController extends SceneEventBusConnection implements Controller {

    private final CurrentUser model;

    /**
     * ControllerImpl constructor. Call SceneEventBusConnection constructor
     */
    protected AbstractMenuController() {
        super();
        model = new UserModel();
    }

    /**
     * Get the UserModel instance.
     * @return the UserModel instance
     */
    public CurrentUser getModel() {
        return model;
    }
}
