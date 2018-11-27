package enumerators;

public enum Level {
	LEVEL_1 (1.0),
	LEVEL_2 (1.2),
	LEVEL_3 (1.3),
	LEVEL_4 (1.4);
	
	private final double difficulty;
	
	private Level(double difficulty) {
		this.difficulty = difficulty;
	}
	
	public double getDifficulty() {
		return difficulty;
	}
}
