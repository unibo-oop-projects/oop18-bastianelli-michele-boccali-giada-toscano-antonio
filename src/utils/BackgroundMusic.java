package utils;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;  

public class BackgroundMusic {
	
	private MediaPlayer musicplayer;
	private String currentFileAudio;
	
	public BackgroundMusic(String fileAudio) {
		this.currentFileAudio = fileAudio;
		
		
		Media mp3MusicFile = new Media(getClass().getClassLoader().getResource(currentFileAudio).toExternalForm()); 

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
		if(musicplayer.getStatus().equals(MediaPlayer.Status.PLAYING)) {
			musicplayer.stop();
		}
		else {
			musicplayer.play();
		}
	}
	
	public void start() {
		musicplayer.play();
	}
	
	public void setVolume(int percentage) {
		if(percentage >= 0 && percentage <= 100) {
			musicplayer.setVolume((double)percentage/100);
		}
	}
}
