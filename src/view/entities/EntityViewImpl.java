package view.entities;

import controller.GameController;
import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.entities.EntityModel;
import view.Camera;

public class EntityViewImpl implements EntityView {

	private final EntityModel entityModel;
	private final ImageView image;
	private final Dimension2D dimension;
	private static final String IMAGE_PATH = "images/";
	
	public EntityViewImpl(final EntityModel entityModel) {
		this.entityModel = entityModel;
		this.dimension = entityModel.getDimension();
		this.image = new ImageView(new Image(IMAGE_PATH + entityModel.getSpecificType().getImageName()));
		initView();
	}
	
	@Override
	public final ImageView getImage() {
		return this.image;
	}

	private void initView() {
		final Point2D position = entityModel.getPhysicEntity().getPosition();
		if (position != null) {
			image.setX(position.getX());
			image.setY(position.getY());
			GameController.getInstance().getViewNodes().add(image);
		}
	}
	
	@Override
	public final void updateView() {
		// test
		//final Point2D position = entityModel.getPhysicEntity().getPosition();
		Point2D position =  Camera.viewPointToCamera(entityModel.getPhysicEntity().getPosition());
		image.setX(position.getX());
		image.setY(position.getY());
	}
	
	public final void hide() {
		GameController.getInstance().getViewNodes().remove(image);
	}
	
	@Override
	public final void show() {
		GameController.getInstance().getViewNodes().add(image);
	}

	@Override
	public final Point2D getViewPosition() {
		return new Point2D(image.getX(), image.getY());
	}

	@Override
	public final void fitViewToDimension(final boolean preserveRatio) {
		image.setPreserveRatio(preserveRatio);
		image.setFitWidth(dimension.getWidth());
		image.setFitHeight(dimension.getHeight());
	}
	

}
