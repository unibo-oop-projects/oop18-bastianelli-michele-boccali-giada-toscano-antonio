package view;

public class Settings {
	
	private static Settings instance = new Settings();
	
	private boolean volume = true;
	
	private Settings() {}

	public static Settings getInstance() {
		return instance;
	}

	public boolean isVolumeOn() {
		return volume;
	}

	public void switchVolume() {
		this.volume = !this.volume;
	}
	
	

}
