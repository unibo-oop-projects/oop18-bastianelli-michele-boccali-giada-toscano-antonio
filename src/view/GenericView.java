package view;

import common.CommonStrings;
import common.EventBusConnection;
import javafx.geometry.Dimension2D;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;

/**
 * Generic view class. This class contains a scene with an AnchorPane as root. 
 * The implementing class is registered on the EventBus.
 */
public abstract class GenericView extends EventBusConnection {

	private static final Dimension2D SCREEN_DIMENSION = new Dimension2D(CommonStrings.WINDOW_HEIGHT, CommonStrings.WINDOW_HEIGHT);

	private Scene scene;
	private AnchorPane anchor;
	
	public GenericView() {
		super();
		this.anchor = new AnchorPane();
		this.scene = new Scene(anchor, SCREEN_DIMENSION.getWidth(), SCREEN_DIMENSION.getHeight());
	}

	/**
	 * Add node in the anchorPane. It must be call to create
	 * @param node to add
	 */
	public void init(Node child){
		this.anchor.getChildren().add(child);
	}

	/**
	 * Add node in the anchorPane and set anchor offset between node and anchor 
	 * @param node
	 * @param top : top offset
	 * @param buttom : buttom offset
	 * @param left : left offset
	 * @param right : right offset
	 */
	public void init(Node child, Double top, Double buttom, Double left, Double right){
		init(child);
		AnchorPane.setTopAnchor(child, top);
		AnchorPane.setBottomAnchor(child, buttom);
		AnchorPane.setLeftAnchor(child, left);
		AnchorPane.setRightAnchor(child, right);
	}
	
	/**
	 * Returns the scene of the generic view with an AnchorPane as root.
	 * @return the scene
	 */
	public Scene getScene() {
		return this.scene;
	}
	
	/**
	 * Returns the anchorPane of the generic view.
	 * @return the anchorPane
	 */
	public AnchorPane getAnchorPane() {
		return this.anchor;
	}
}
