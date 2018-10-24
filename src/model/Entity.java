package model;

import javafx.geometry.Point2D;

public interface Entity {
	
	public Point2D getPosition();
	
	public int getPositionX();
	
	public int getPositionY();
	
	public void moveY();
	
	public void update();

}
