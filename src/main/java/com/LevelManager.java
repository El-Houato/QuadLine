package com;

import com.core.Level;
import com.util.json.JSONFileManager;

public class LevelManager {
    private static Level currentLevel;

    public static Level loadLevel(int levelNumber) {
        JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");
        int levelSize = (levelNumber==0) ? 3 : 5 ;
        currentLevel = new Level(levelSize);
        currentLevel.createLevel(levelNumber);
        System.out.println("Level " + levelNumber + " chargé !");
        return currentLevel;
    }

    public static Level getCurrentLevel() {
        return currentLevel;
    }
}
