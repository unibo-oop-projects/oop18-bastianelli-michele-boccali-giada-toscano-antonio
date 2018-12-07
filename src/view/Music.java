package view;

import java.util.Optional;

import common.Log;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public final class Music {

	private final static Music INSTANCE = new Music();
	
	private Optional<MediaPlayer> mediaPlayer;
	private boolean isMusicOn;
	
	private Music() {}
	

	public void loadTune(final String path) {
		try {
			mediaPlayer = Optional.ofNullable(new MediaPlayer(new Media(getClass().getClassLoader().getResource(path).toExternalForm())));
			mediaPlayer.ifPresent(e -> e.setCycleCount(MediaPlayer.INDEFINITE));
			this.start();
		} catch (Exception e) {
			Log.add("Music not supported " + e.getMessage());
		}
		
    }
	
	public void switchAudioMode() {
		if(isMusicOn) {
			this.stop();
		}
		else {
			this.start();
		}
	}
	
	public void start() {
		mediaPlayer.ifPresent(e-> {
			e.play();
			isMusicOn = true;
		});
	}
	
	public void stop() {
		mediaPlayer.ifPresent(e-> {
			e.stop();
			isMusicOn = false;
		});
	}

	public static Music getInstance() {
		return INSTANCE;
	}
}
