package com.model;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private static final Map<String, Clip> soundClips = new HashMap<>();
    private Clip currentMusic;

    //TODO: Charger les autres musiques selon les besoin
    public void loadSounds() {
        addSound("MainMenuTheme", "assets/audio/ost/1-01. Main Menu Theme.wav");
        addSound("Chapter0", "assets/audio/ost/1-02. Chapter 0 - Overture to Adventures.wav");
        addSound("Chapter1", "assets/audio/ost/1-03. Chapter 1 - A New Chapter Begins!.wav");
        // addSound("Chapter2", "assets/audio/ost/1-04. Chapter 2.wav");
        addSound("Chapter3", "assets/audio/ost/1-05. Chapter 3 - The game is afoot!.wav");
        // addSound("Chapter4", "assets/audio/ost/1-06. Chapter 4.wav");
        // addSound("Chapter5", "assets/audio/ost/1-07. Chapter 5.wav");
        System.out.println("MainMenuTheme loaded: " + soundClips.containsKey("MainMenuTheme"));
    }

    // Ajouter un son
    private void addSound(String name, String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("Fichier introuvable: " + file.getAbsolutePath());
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            soundClips.put(name, clip);
            System.out.println("Son ajouté : " + name);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Erreur lors de l'ajout du son '" + name + "': " + e.getMessage());
        }
    }

    // Jouer une musique
    public void playMusic(String name, boolean loop) {
        stopCurrentMusic();

        currentMusic = soundClips.get(name);
        System.out.println("Playing music: " + name);
        System.out.println("MainMenuTheme exists: " + soundClips.containsKey("MainMenuTheme"));
        if (currentMusic != null) {
            currentMusic.setFramePosition(0);
            if (loop) {
                currentMusic.loop(Clip.LOOP_CONTINUOUSLY);
            }
            currentMusic.start();
        } else {
            System.err.println("Aucune musique trouvée pour la clé : " + name);
        }
    }

    // Stopper la musique actuelle
    public void stopCurrentMusic() {
        if (currentMusic != null && currentMusic.isRunning()) {
            currentMusic.stop();
        }
    }

    // Jouer un effet sonore
    public void playSoundEffect(String name) {
        Clip clip = soundClips.get(name);
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.setFramePosition(0);
            clip.start();
        } else {
            System.err.println("Aucun son trouvé pour la clé : " + name);
        }
    }

    // Vérifier si un son existe
    public boolean hasSound(String name) {
        return soundClips.containsKey(name);
    }

    // Obtenir le nombre de sons stockés
    public int getSoundCount() {
        return soundClips.size();
    }
}
