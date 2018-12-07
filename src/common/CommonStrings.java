package common;

import javafx.stage.Screen;

public class CommonStrings {

	public static final int WINDOW_WIDTH = (int) (Screen.getPrimary().getVisualBounds().getMaxX() * 0.3);
	public static final int WINDOW_HEIGHT = (int) (Screen.getPrimary().getVisualBounds().getMaxY() * 0.8);
	public static final double SCALING_FACTOR = 1.1;
	
	public static final char FIELD_SEPARATOR = ';';
	public static final String FILE_SEPARATOR = System.getProperty("file.separator");
	public static final String LOGIN_FILE = System.getProperty("user.dir") + FILE_SEPARATOR + "PlayersData.txt";
	public static final String MUSIC_PATH = System.getProperty("user.dir") + FILE_SEPARATOR + "resources" + FILE_SEPARATOR + "music" + FILE_SEPARATOR;
	
	
	public static final String KEY = "JumpManiaProject";
}
