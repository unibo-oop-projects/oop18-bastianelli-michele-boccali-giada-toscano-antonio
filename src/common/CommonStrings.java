package common;

import java.awt.Toolkit;

/**
 * Class with constant strings
 */
public class CommonStrings {

	public static final int WINDOW_WIDTH = (int) (Toolkit.getDefaultToolkit().getScreenSize().width * 0.3);
	public static final int WINDOW_HEIGHT = (int) (Toolkit.getDefaultToolkit().getScreenSize().height * 0.8);
	
	public static final char FIELD_SEPARATOR = ';';
	public static final String FILE_SEPARATOR = System.getProperty("file.separator");
	public static final String LOGIN_FILE = System.getProperty("user.dir") + FILE_SEPARATOR + "PlayersData.txt";
	
	public static final String KEY = "JumpManiaProject";
}
