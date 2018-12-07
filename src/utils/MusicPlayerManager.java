package utils;

import java.util.Optional;

import common.CommonStrings;

/*
 * Work in progress, don't use
 */
public final class MusicPlayerManager {

	private static final MusicPlayerManager INSTANCE = new MusicPlayerManager();
	private BackgroundMusic currentTrack;
	
	private MusicPlayerManager() {}

	public static MusicPlayerManager getInstance() {
		return INSTANCE;
	}

	public Optional<BackgroundMusic> getBackgroundTrack() {
		return Optional.ofNullable(currentTrack);
	}
	
	public void setBackgroundMusic(final String fileAudio) {
		this.currentTrack = new BackgroundMusic(CommonStrings.MUSIC_PATH + fileAudio);
	}
	
}
