package com.controller;

import com.model.SoundManager;

public class SoundController {
    private SoundManager soundManager;

    public SoundController() {
        this.soundManager = new SoundManager();
        this.soundManager.loadSounds();
    }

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

    public void playSoundEffect(String effectName) {
        soundManager.playSoundEffect(effectName);
    }

    public void stopAllSounds() {
        soundManager.stopCurrentMusic();
    }
}
