package enumerators;

import common.CommonStrings;

public enum FileAudio {

	TRACK_1("Fireflies.mp3");
	
	
	private String fileName;
	
	private FileAudio(String fileName) {
		this.fileName = fileName;
	}
	
	public String getFileName() {
		return "music" + CommonStrings.FILE_SEPARATOR + fileName;
	}
	
}
