package utils;

import java.io.File;
import java.io.IOException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class BackgroundMusic {
	
	private final String currentFileAudio;
	private Boolean isOn = false;
	private Clip clip;
	
	public BackgroundMusic(final String urlAudio) {
		this.currentFileAudio = urlAudio;
		
		/*AudioInputStream stream;
		try {
			stream = AudioSystem.getAudioInputStream(new File(urlAudio));
			final DataLine.Info info = new DataLine.Info(Clip.class, stream.getFormat());
			clip = (Clip) AudioSystem.getLine(info);
			clip.open(stream);
			clip.start();
		} catch (UnsupportedAudioFileException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (LineUnavailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
	}
	
	public String getFileAudio() {
		return currentFileAudio;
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
		clip.loop(Clip.LOOP_CONTINUOUSLY);
		clip.start();
		isOn = true;
	}
	
	public void stop() {
		clip.stop();
		isOn = false;
	}
}
