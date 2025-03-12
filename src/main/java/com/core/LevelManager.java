package com.core;

import com.util.json.JSONFileManager;

public class LevelManager {
    private Level currentLevel;

    public void loadLevel(int levelNumber) {
        JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");
        int levelSize = (int) reader.read("nmb");
        currentLevel = new Level(levelSize);
        currentLevel.createTestLevel(levelNumber);
        System.out.println("Level " + levelNumber + " chargé !");
    }

    public Level getCurrentLevel() {
        return currentLevel;
    }
}
