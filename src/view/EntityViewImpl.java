package view;

import java.io.InputStream;

import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;;

public class EntityViewImpl implements EntityView {
	
	private String imageName;
	private Node entityNode;
	private boolean visible;
	
	public EntityViewImpl(String imageName, int width, int height) {
		this.imageName = imageName;
		initView(width, height);
	}
	
	public Node getView() {
		return this.entityNode;
	}

	private void initView(int width, int height) {
		InputStream stream = this.getClass().getResourceAsStream("/res/images/" + imageName);
		entityNode = new ImageView(new Image(stream));
		//aggiungere bbox
	}

	@Override
	public boolean isVisible() {
		return this.visible;
	}

	@Override
	public void setVisible(boolean bool) {
		this.visible = bool;
	}

	@Override
	public void updateView(Point2D coordinates) {
		entityNode.setTranslateX(coordinates.getX());
		entityNode.setTranslateY(coordinates.getY());
	}

}
