package utils;

import java.io.File;
import java.util.Optional;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;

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
		this.currentTrack = new BackgroundMusic("resources/music/" + fileAudio);
	}
	
	public static void playClip(final String filename)
    {
        try
        {
            final Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(new File("resources/music/" + filename)));
            clip.setFramePosition(0);
            clip.start();
            clip.addLineListener(new LineListener() {
               
                @Override
                public void update(final LineEvent event) {
                    if (event.getType().equals(LineEvent.Type.CLOSE)) {
                        clip.close();
                    }
                }
            });
           
        }
        catch (Exception exc)
        {
            exc.printStackTrace(System.out);
        }
    }
	
}
