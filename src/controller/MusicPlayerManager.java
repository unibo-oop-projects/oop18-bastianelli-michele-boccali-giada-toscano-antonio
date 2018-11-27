package controller;

import enumerators.FileAudio;
import model.BackgroundMusic;

public class MusicPlayerManager {

	private static final MusicPlayerManager INSTANCE = new MusicPlayerManager();
	private BackgroundMusic currentTrack;
	
	private MusicPlayerManager() {
		currentTrack = new BackgroundMusic(FileAudio.TRACK_1.getFileName());
	}

	public static MusicPlayerManager getInstance() {
		return INSTANCE;
	}

	public BackgroundMusic getTrack() {
		return currentTrack;
	}
	
	public void setTrack(String fileAudio) {
		this.currentTrack = new BackgroundMusic(fileAudio);
	}
	
	
}
