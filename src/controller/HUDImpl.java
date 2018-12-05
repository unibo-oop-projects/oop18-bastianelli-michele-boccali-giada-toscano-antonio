package controller;

/**
 * HUD implementation.
 */
public class HUDImpl implements HUD {
	
	private int score;
	private int coins;
	private double maxHeight;
	
	public HUDImpl() {
		this.score = 0;
		this.coins = 0;
	}

	@Override
	public void addScore(final int score) {
		this.score += score;
	}

	@Override
	public int getScore() {
		return this.score;
	}

	@Override
	public void resetScore() {
		this.score = 0;
	}

	@Override
	public void addCoins(final int coins) {
		this.coins += coins;
	}

	@Override
	public void removeCoins(final int coins) {
		this.coins -= coins;
	}

	@Override
	public int getCoins() {
		return this.coins;
	}

	@Override
	public int getMaxHeight() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void setMaxHeight(final double currentY) {
		if (currentY > this.maxHeight) { 
			this.maxHeight = currentY;
		}
	}

}
