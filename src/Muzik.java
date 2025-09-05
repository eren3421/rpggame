import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
public class Muzik {
	private Clip clip;
	private AudioInputStream ais;
	public Muzik(File f) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		ais=AudioSystem.getAudioInputStream(f);
		clip=AudioSystem.getClip();
		clip.open(ais);
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	public void beklet() {
		clip.stop();
		clip.setMicrosecondPosition(0);
	}
	public void kapat() {
		clip.close();
	}
	public void ac() {
		clip.start();
	}
}
