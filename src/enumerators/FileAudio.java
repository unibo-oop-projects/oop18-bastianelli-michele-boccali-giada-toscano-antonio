package enumerators;

public enum FileAudio {

	TRACK_1("background_01.wav");
	
	private String fileName;
	
	private FileAudio(final String fileName) {
		this.fileName = fileName;
	}
	
	public String getFileName() {
		return fileName;
	}
	
}
