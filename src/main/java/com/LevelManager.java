package com;

import com.core.Level;

public class LevelManager {
    private static Level currentLevel;

    public static Level loadLevel(int levelNumber) {
        int levelSize = (levelNumber == 0) ? 3 : 5;
        currentLevel = new Level(levelSize);
        currentLevel.createLevel(levelNumber);
        return currentLevel;
    }

    public static Level reloadCurrentLevel() {
        if (currentLevel != null) {
            int id = currentLevel.getLevelNumber();
            currentLevel.createLevel(id);
        } else {
            System.out.println("No level loaded to reload.");
        }
        return currentLevel;
    }

    public static Level getCurrentLevel() {
        return currentLevel;
    }
}
