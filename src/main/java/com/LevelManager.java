package com;

import com.core.Level;
import com.util.sound.SoundManager;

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
            SoundManager.playMusic();
        } else {
            System.out.println("No level loaded to reload.");
        }
        return currentLevel;
    }

    public static Level getCurrentLevel() {
        return currentLevel;
    }
}
