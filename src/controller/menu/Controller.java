package controller.menu;

import common.events.MsgEvent;
import javafx.scene.Scene;

/**
 * Generic controller. It must control a view
 */
public interface Controller {

    /**
     * Send a MsgEvent to the controller. This message are used to implements
     * communication between view and controller
     */
    void sendMsgEvent(MsgEvent event);

    /**
     * @return scene from the view
     */
    Scene getScene();
}