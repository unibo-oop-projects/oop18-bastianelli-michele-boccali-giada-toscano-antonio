package enumerators;

public enum Level {
    LEVEL_1(1.0, "sky.jpg"), LEVEL_2(1.2, "fire.jpg"), LEVEL_3(1.3, "space.jpg");

    private final double difficulty;
    private final String backgroundPath;

    private Level(final double difficulty, final String backgroundPath) {
        this.difficulty = difficulty;
        this.backgroundPath = backgroundPath;
    }

    public double getDifficulty() {
        return difficulty;
    }

    public String getBackgroundPath() {
        return "images/" + backgroundPath;
    }
}
