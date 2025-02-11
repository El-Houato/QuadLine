package com.model;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe pour gérer les musiques et les bruitages du jeu.
 * Permet de charger, jouer et arrêter des musiques et des effets sonores.
 */
public class SoundManager {

    // Pour stockers les sons sous la forme clé-valeur
    private static final Map<String, Clip> soundClips = new HashMap<>();
    private Clip currentMusic;

    // TODO: Charger les autres musiques selon les besoin

    /**
     * Méthode permettant de charger tout les sons du jeu.
     */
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

    /**
     * Permet d'ajouter un son à la liste des sons.
     * 
     * @param name     la clé unique du son
     * @param filePath le chemin du fichier sonore
     */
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
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Erreur lors de l'ajout du son '" + name + "': " + e.getMessage());
        }
    }

    /**
     * Permet de jouer une musique pendant l'exécution du jeu
     * @param name la clé de la musique à jouer
     * @param loop indique si la musique doit se relancer à l'infinie
     */
    public void playMusic(String name, boolean loop) {
        stopCurrentMusic();

        currentMusic = soundClips.get(name);
    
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

    /**
     * Arrête la musique en cours
     */
    public void stopCurrentMusic() {
        if (currentMusic != null && currentMusic.isRunning()) {
            currentMusic.stop();
        }
    }

    /**
     * Permet de jouer un bruitage sans couper la musique
     * @param name la clé du bruitage à produire
     */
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

    /**
     * Vérifie si un son est bien présent dans la liste
     * @param name la clé du son recherché
     * @return
     */
    public boolean hasSound(String name) {
        return soundClips.containsKey(name);
    }

    /**
     * Indique le nombre de sons présent dans le jeu
     * @return la nombre de son total du jeu
     */
    public int getSoundCount() {
        return soundClips.size();
    }
}
