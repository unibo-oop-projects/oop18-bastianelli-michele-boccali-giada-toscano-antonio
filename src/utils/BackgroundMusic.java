package utils;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;  

public class BackgroundMusic {
	
	private final MediaPlayer musicplayer;
	private final String currentFileAudio;
	private Boolean isOn = false;
	
	public BackgroundMusic(final String fileAudio) {
		this.currentFileAudio = fileAudio;
		
		
		final Media mp3MusicFile = new Media(getClass().getClassLoader().getResource(currentFileAudio).toExternalForm()); 

        musicplayer = new MediaPlayer(mp3MusicFile);
        musicplayer.setAutoPlay(true);
        musicplayer.setOnEndOfMedia(new Runnable() {
        	public void run() {
		        musicplayer.seek(Duration.ZERO); 
        	}
        });	
	}
	
	public String getFileAudio() {
		return this.currentFileAudio;
	}
	
	public void switchAudioMode() {
		if(isOn) {
			this.stop();
		}
		else {
			this.start();
		}
	}
	
	public void start() {
		musicplayer.play();
		isOn = true;
	}
	
	public void stop() {
		musicplayer.play();
		isOn = false;
	}
	
	public void setVolume(final int percentage) {
		if(percentage >= 0 && percentage <= 100) {
			musicplayer.setVolume((double)percentage/100);
		}
	}
}
