package view;

import common.Log;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.entities.EntityModel;

public class EntityViewImpl implements EntityView {
	
	private EntityModel entityModel;
	private ImageView image;
	private Dimension2D dimension;
	private Camera camera;
	
	public EntityViewImpl(EntityModel entityModel) {
		this.entityModel = entityModel;
		this.dimension = entityModel.getDimension();
		this.image = new ImageView(new Image("images/" + entityModel.getImageName()));
		this.updateView();
		Log.add(image.getX() + " " + image.getY());
		this.show();
	}

	public ImageView getImage() {
		return this.image;
	}

	public void updateView() {
		// test
		Point2D position = entityModel.getPhysicEntity().getPosition();
		//Point2D position =  camera.physicsPointToCamera(entityModel.getPhysicEntity().getPosition());
		image.setX(position.getX());
		image.setY(position.getY());
	}
	
	public void hide() {
		GameView.getInstance().getRoot().getChildren().remove(image);
	}
	
	public void show() {
		GameView.getInstance().getRoot().getChildren().add(image);
	}

	@Override
	public Point2D getViewPosition() {
		return new Point2D(image.getX(), image.getY());
	}

	@Override
	public void fitViewToDimension(boolean preserveRatio) {
		image.setPreserveRatio(preserveRatio);
		image.setFitWidth(dimension.getWidth());
		image.setFitHeight(dimension.getHeight());
	}
	

}
