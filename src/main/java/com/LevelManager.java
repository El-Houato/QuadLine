package com;

import com.core.Level;

public class LevelManager {
    private static Level currentLevel;

    public static Level loadLevel(int levelNumber) {
        int levelSize = (levelNumber == 0) ? 3 : 5;
        currentLevel = new Level(levelSize);
        String levelName = "level" + levelNumber + ".json";
        currentLevel.createLevel(levelName);
        return currentLevel;
    }

    public static Level reloadCurrentLevel() {
        if (currentLevel != null) {
            String id = currentLevel.getLevelName();
            currentLevel.createLevel(id);
        } else {
            System.out.println("No level loaded to reload.");
        }
        return currentLevel;
    }

    public static Level loadLevelEditor(String name) {
        currentLevel = new Level(5);
        currentLevel.createLevelEditor(name);
        return currentLevel;
    }

    public static Level reloadCurrentLevelEditor() {
        if (currentLevel != null) {
            String id = currentLevel.getLevelName();
            currentLevel.createLevelEditor(id);
        } else {
            System.out.println("No levelEditor loaded to reload.");
        }
        return currentLevel;
    }

    public static Level getCurrentLevel() {
        return currentLevel;
    }
}
