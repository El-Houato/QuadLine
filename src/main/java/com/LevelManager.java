package com;

import com.core.Level;

/**
 * <h1>LevelManager</h1>
 * <p>
 * The <b>LevelManager</b> class provides static utility methods for loading,
 * reloading,
 * and managing the current game level and level editor. It acts as a central
 * access point
 * for level creation and retrieval throughout the application.
 * </p>
 *
 * <h2>Features:</h2>
 * <ul>
 * <li>Load a level by number or by name (for the editor).</li>
 * <li>Reload the current level or editor level.</li>
 * <li>Retrieve the current loaded level instance.</li>
 * </ul>
 *
 * <h2>Usage:</h2>
 * <p>
 * Use <code>LevelManager.loadLevel(int)</code> to load a level by number,
 * <code>LevelManager.reloadCurrentLevel()</code> to reload the current level,
 * and <code>LevelManager.getCurrentLevel()</code> to access the current level
 * instance.
 * </p>
 * @author Marc YOUNAN
 * @author Ouahid HOUAT
 * @author Mohamed IBRIR
 * @version 3.0
 */
public class LevelManager {
    private static Level currentLevel;

    /**
     * Loads a level by its number and sets it as the current level.
     *
     * @param levelNumber The number of the level to load.
     * @return The loaded {@link Level} instance.
     */
    public static Level loadLevel(int levelNumber) {
        int levelSize = (levelNumber == 0) ? 3 : 5;
        currentLevel = new Level(levelSize);
        String levelName = "level" + levelNumber + ".json";
        currentLevel.createLevel(levelName);
        return currentLevel;
    }

    /**
     * Reloads the currently loaded level, if any.
     *
     * @return The reloaded {@link Level} instance, or null if no level is loaded.
     */
    public static Level reloadCurrentLevel() {
        if (currentLevel != null) {
            String id = currentLevel.getLevelName();
            currentLevel.createLevel(id);
        } else {
            // System.out.println("No level loaded to reload.");
        }
        return currentLevel;
    }

    /**
     * Loads a level for the editor by its name and sets it as the current level.
     *
     * @param name The name of the level file to load in the editor.
     * @return The loaded {@link Level} instance for the editor.
     */
    public static Level loadLevelEditor(String name) {
        currentLevel = new Level(5);
        currentLevel.createLevelEditor(name);
        return currentLevel;
    }

    /**
     * Reloads the currently loaded level editor, if any.
     *
     * @return The reloaded {@link Level} instance for the editor, or null if none
     *         is loaded.
     */
    public static Level reloadCurrentLevelEditor() {
        if (currentLevel != null) {
            String id = currentLevel.getLevelName();
            currentLevel.createLevelEditor(id);
        } else {
            // System.out.println("No levelEditor loaded to reload.");
        }
        return currentLevel;
    }

    /**
     * Returns the currently loaded level instance.
     *
     * @return The current {@link Level}, or null if none is loaded.
     */
    public static Level getCurrentLevel() {
        return currentLevel;
    }
}