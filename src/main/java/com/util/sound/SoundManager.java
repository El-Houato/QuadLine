package com.util.sound;

import javax.sound.sampled.*;

import com.model.SceneManager.GameMode;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Classe pour gérer les musiques et les bruitages du jeu.
 * Permet de charger, jouer et arrêter des musiques et des effets sonores.
 */
public class SoundManager {

    public static enum SceneMusic {

        TITLE_SCREEN,
        CHAPTER_0,
        CHAPTER_1,
        CHAPTER_2,
        CHAPTER_3,
        CHAPTER_4,
        CHAPTER_5;
    }

    // Pour stockers les sons sous la forme clé-valeur
    private static final Map<SceneMusic, Clip> soundClips = new HashMap<>();
    private static Clip currentMusic;

    // TODO: Charger les autres musiques selon les besoin

    /**
     * Méthode permettant de charger tout les sons du jeu.
     */
    static {
        addSound(SceneMusic.TITLE_SCREEN, "assets/audio/ost/1-01. Main Menu Theme.wav");
        addSound(SceneMusic.CHAPTER_0, "assets/audio/ost/1-02. Chapter 0 - Overture to Adventures.wav");
        addSound(SceneMusic.CHAPTER_1, "assets/audio/ost/1-03. Chapter 1 - A New Chapter Begins!.wav");
        // addSound(SceneMusic.CHAPTER_2, "assets/audio/ost/1-04. Chapter 2.wav");
        addSound(SceneMusic.CHAPTER_3, "assets/audio/ost/1-05. Chapter 3 - The game is afoot!.wav");
        // addSound(SceneMusic.CHAPTER_4, "assets/audio/ost/1-06. Chapter 4.wav");
        // addSound(SceneMusic.CHAPTER_5, "assets/audio/ost/1-07. Chapter 5.wav");

    }

    /**
     * Permet d'ajouter un son à la liste des sons.
     * 
     * @param name     la clé unique du son
     * @param filePath le chemin du fichier sonore
     */
    private static void addSound(SceneMusic name, String filePath) {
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

    public static void playMusicForScene(SceneMusic scene, boolean loop) {
        if (scene != null) {
            playMusic(scene, loop);
        } else {
            System.err.println("Aucune musique trouvée pour la scène : " + scene);
        }
    }

    public static void playMusicForScene(GameMode mode, boolean loop) {

        // TODO: Attribuer les bonnes musiques aux bons modes de jeux
        switch (mode) {
            case MAIN_SCREEN:
                playMusicForScene(SceneMusic.TITLE_SCREEN, loop);
                break;
            case STORY_MODE:
                playMusicForScene(SceneMusic.CHAPTER_0, loop);
                break;
            case CHALLENGE_MODE:
                playMusicForScene(SceneMusic.CHAPTER_1, loop);
                break;
            case SURVIVAL_MODE:
                playMusicForScene(SceneMusic.CHAPTER_3, loop);
                break;
            case MULTIPLAYER_MODE:
                playMusicForScene(SceneMusic.CHAPTER_1, loop);
                break;

            default:
                break;
        }
    }

    public static void playMusic(SceneMusic name, boolean loop) {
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
    public static void stopCurrentMusic() {
        if (currentMusic != null && currentMusic.isRunning()) {
            currentMusic.stop();
        }
    }

    /**
     * Permet de jouer un bruitage sans couper la musique
     * 
     * @param name la clé du bruitage à produire
     */
    public static void playSoundEffect(SceneMusic name) {
        try (Clip clip = soundClips.get(name)) {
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
    }

    /**
     * Vérifie si un son est bien présent dans la liste
     * 
     * @param name la clé du son recherché
     * @return
     */
    public static boolean hasSound(SceneMusic name) {
        return soundClips.containsKey(name);
    }

    /**
     * Indique le nombre de sons présent dans le jeu
     * 
     * @return la nombre de son total du jeu
     */
    public static int getSoundCount() {
        return soundClips.size();
    }
}
