package com.controller;

import com.model.SoundManager;

/**
 * La classe SoundController gère la lecture des musiques et des effets sonores
 * en fonction de l'état du jeu.
 */
public class SoundController {
    private SoundManager soundManager;

    /**
     * Constructeur de la classe SoundController.
     * Initialise le SoundManager et charge les sons.
     */
    public SoundController() {
        this.soundManager = new SoundManager();
        this.soundManager.loadSounds();
    }

    /**
     * Joue la musique appropriée en fonction de l'état du jeu.
     * 
     * @param scene L'état actuel du jeu (ex: "TITLE_SCREEN", "CHAPTER_0", etc.).
     */
    public void playMusicForGameState(String scene) {
        switch (scene) {
            case "TITLE_SCREEN":
                soundManager.playMusic("MainMenuTheme", true);
                break;
            case "CHAPTER_0":
                soundManager.playMusic("Chapter0", true);
                break;
            case "CHAPTER_1":
                soundManager.playMusic("Chapter1", true);
                break;
            case "CHAPTER_2":
                soundManager.playMusic("Chapter2", true);
                break;
            case "CHAPTER_3":
                soundManager.playMusic("Chapter3", true);
                break;
            case "CHAPTER_4":
                soundManager.playMusic("Chapter4", true);
                break;
            case "CHAPTER_5":
                soundManager.playMusic("Chapter5", true);
                break;

            // TODO: Ajouter les autres musiques selon les besoins
            default:
                soundManager.stopCurrentMusic();
                break;
        }
    }

    /**
     * Joue un effet sonore spécifique.
     * 
     * @param effectName Le nom de l'effet sonore à jouer.
     */
    public void playSoundEffect(String effectName) {
        soundManager.playSoundEffect(effectName);
    }

    /**
     * Arrête toutes les musiques en cours de lecture.
     */
    public void stopAllSounds() {
        soundManager.stopCurrentMusic();
    }
}
