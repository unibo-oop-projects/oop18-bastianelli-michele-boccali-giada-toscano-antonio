package model;

import javafx.geometry.Point2D;
import view.EntityView;

public abstract class AbstractMovableEntity implements Entity {
	
	protected EntityView entityView;
	protected Point2D position;
	protected int movementY;
	protected int movementX;
	protected boolean isAlive;
	
	@Override
	public Point2D getPosition() {
		return this.position;
	}

	@Override
	public int getPositionX() {
		return (int) this.position.getX();
	}

	@Override
	public int getPositionY() {
		return (int) this.position.getY();
	}
	
	public void setAlive(boolean value) {
		this.isAlive = value;
	}
	
	public boolean isAlive() {
		return this.isAlive;
	}
	
	public abstract void moveY();
	
	public abstract void moveX();

	public abstract Point2D calculateNextPosition();

	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}


}
