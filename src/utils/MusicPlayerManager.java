package utils;

import enumerators.FileAudio;

/*
 * Work in progress, don't use
 */
public final class MusicPlayerManager {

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
	
	public void setTrack(final String fileAudio) {
		this.currentTrack = new BackgroundMusic(fileAudio);
	}
	
	
}
