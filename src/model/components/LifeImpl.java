package model.components;

import model.entities.EntityModel;

/**
 * Implementation of {@link Life}
 */
public class LifeImpl extends AbstractComponent implements Life {
	
	private int minLife;
	private int maxLife;
	private int currentLife;

	/**
	 * @param minLife 
	 * 			the minimum value of life allowed to keep the entities alive
	 * @param maxLife
	 * 			the max value of life allowed
	 * @param currentLife
	 * 			the starting value of life that the entity must keep
	 */
	public LifeImpl(EntityModel owner, int minLife, int maxLife, int currentLife) {
		super(owner);
		this.minLife = minLife;
		this.maxLife = maxLife;
		this.currentLife = currentLife;
	}

	@Override
	public int getLife() {
		return this.currentLife;
	}

	@Override
	public void setLife(int lifeToSet) {
		if(lifeToSet < 0) {
			//error
		}
		this.currentLife = Math.min(maxLife, lifeToSet);
	}

	@Override
	public void increaseLife(int lifeToAdd) {
		this.currentLife = Math.min(maxLife, currentLife+lifeToAdd);
	}

	@Override
	public boolean decreaseLife(int lifeToRemove) {
		this.currentLife = currentLife - lifeToRemove;
		if(currentLife < minLife) {
			//entity is dead
			return false;
		} else {
			return true;
		}
	}

}
