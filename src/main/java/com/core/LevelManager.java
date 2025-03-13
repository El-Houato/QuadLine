package com.core;

import com.util.json.JSONFileManager;

public class LevelManager {
    private static Level currentLevel;

    public static Level loadLevel(int levelNumber) {
        JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");
        int levelSize = (int) reader.read("nmb");
        currentLevel = new Level(levelSize);
        currentLevel.createTestLevel(levelNumber);
        System.out.println("Level " + levelNumber + " chargé !");
        return currentLevel;
    }

    public static Level getCurrentLevel() {
        return currentLevel;
    }
}
