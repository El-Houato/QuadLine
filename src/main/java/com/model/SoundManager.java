package com.model;

import javax.sound.sampled.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private Map<String, Clip> soundClips = new HashMap<>();
    private Clip currentMusic;

    public void loadSound(String name, String filePath) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(filePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            soundClips.put(name, clip);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playMusic(String name, boolean loop) {
        stopCurrentMusic(); 

        currentMusic = soundClips.get(name);
        if (currentMusic != null) {
            currentMusic.setFramePosition(0);
            if (loop) {
                currentMusic.loop(Clip.LOOP_CONTINUOUSLY);
            }
            currentMusic.start();
        }
    }

    public void stopCurrentMusic() {
        if (currentMusic != null && currentMusic.isRunning()) {
            currentMusic.stop();
        }
    }

    public void playSoundEffect(String name) {
        Clip clip = soundClips.get(name);
        if (clip != null) {
            clip.setFramePosition(0);
            clip.start();
        }
    }
}
