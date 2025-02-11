package com.model;

import javax.sound.sampled.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private Map<String, Clip> soundClips = new HashMap<>();
    private Clip currentMusic;

    //TODO: Charger les autres musiques selon les besoin
    public void loadSounds() {
        loadSound("MainMenuTheme", "assets/audio/ost/1-01. Main Menu Theme.wav");
        loadSound("Chapter0", "assets/audio/ost/1-02. Chapter 0 - Overture to Adventures.wav");
        loadSound("Chapter1", "assets/audio/ost/1-03. Chapter 1 - A New Chapter Begins!.wav");
        // loadSound("Chapter2", "assets/audio/ost/1-04. Chapter 2.wav");
        loadSound("Chapter3", "assets/audio/ost/1-05. Chapter 3 - The game is afoot!.wav");
        // loadSound("Chapter4", "assets/audio/ost/1-06. Chapter 4.wav");
        // loadSound("Chapter5", "assets/audio/ost/1-07. Chapter 5.wav");

    }

    private void loadSound(String name, String filePath) {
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
