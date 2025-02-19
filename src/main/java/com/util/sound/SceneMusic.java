package com.util.sound;

public enum SceneMusic {

    TITLE_SCREEN("MainMenuTheme"),
    CHAPTER_0("Chapter0"),
    CHAPTER_1("Chapter1"),
    CHAPTER_2("Chapter2"),
    CHAPTER_3("Chapter3"),
    CHAPTER_4("Chapter4"),
    CHAPTER_5("Chapter5"),
    ;

    private final String musicName;

    SceneMusic(String musicName) {
        this.musicName = musicName;
    }

    public String getMusicName() {
        return this.musicName;
    }

    public static String getMusicForScene(String scene) {
        try {
            return SceneMusic.valueOf(scene).getMusicName();
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}