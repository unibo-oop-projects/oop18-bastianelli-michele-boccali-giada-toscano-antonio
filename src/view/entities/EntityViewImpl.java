package view.entities;

import common.Log;
import controller.GameController;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.entities.EntityModel;
import view.Camera;

public class EntityViewImpl implements EntityView {
	
	private EntityModel entityModel;
	private ImageView image;
	private Dimension2D dimension;
	
	public EntityViewImpl(EntityModel entityModel) {
		this.entityModel = entityModel;
		this.dimension = entityModel.getDimension();
		this.image = new ImageView(new Image("images/" + entityModel.getImageName()));
		initView();
	}
	
	public ImageView getImage() {
		return this.image;
	}

	private void initView() {
		//Point2D position = entityModel.getPhysicEntity().getPosition();
		Point2D position =  Camera.viewPointToCamera(entityModel.getPhysicEntity().getPosition());


		image.setX(position.getX());
		image.setY(position.getY());
		GameController.getInstance().getViewNodes().add(image);
	}
	
	@Override
	public void updateView() {
		// test
		//Point2D position = entityModel.getPhysicEntity().getPosition();
		Point2D position =  Camera.viewPointToCamera(entityModel.getPhysicEntity().getPosition());
		image.setX(position.getX());
		image.setY(position.getY());
	}
	
	@Override
	public void hide() {
		GameController.getInstance().getViewNodes().remove(image);
	}
	
	@Override
	public void show() {
		GameController.getInstance().getViewNodes().add(image);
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
