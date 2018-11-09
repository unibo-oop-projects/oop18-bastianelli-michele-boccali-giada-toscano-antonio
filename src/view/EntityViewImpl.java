package view;

import javafx.geometry.Dimension2D;
import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.EntityModel;

public class EntityViewImpl implements EntityView {
	
	private EntityModel entityModel;
	private ImageView image;
	private Dimension2D dimension;
	private Group root;
	
	public EntityViewImpl(EntityModel entityModel) {
		this.entityModel = entityModel;
		this.dimension = entityModel.getDimension();
		root = GameView.getInstance().getRoot();
		image = new ImageView(new Image("/images/" + entityModel.getImageName()));
		image.setPreserveRatio(true);
		updateView();
		show();
	}

	public ImageView getImage() {
		return this.image;
	}

	public void updateView() {
		Point2D position =  entityModel.getPosition();
		//aggiustare la posizione con i dati della camera
		image.setX(position.getX());
		image.setY(position.getY());
	}
	
	public void hide() {
		root.getChildren().remove(image);
		image.setVisible(false);
	}
	
	public void show() {
		root.getChildren().add(image);
		image.setVisible(true);
	}

	@Override
	public Point2D getViewPosition() {
		return	new Point2D(image.getX(), image.getY());
	}

	@Override
	public void fitViewToDimension(boolean preserveRatio) {
		image.setPreserveRatio(preserveRatio);
		image.setFitWidth(dimension.getWidth());
		image.setFitHeight(dimension.getHeight());
	}
	

}
