package com;

import com.core.Level;
import com.core.graph.QuadLineNode;
import com.util.json.JSONFileManager;

public class LevelManager {
    private static Level currentLevel;

    public static Level loadLevel(int levelNumber) {
        JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");
        int levelSize = (levelNumber==0) ? 3 : 5 ;
        currentLevel = new Level(levelSize);
        currentLevel.createLevel(levelNumber);
        System.out.println("Chargement du niveau 0...");
    System.out.println("Graph nodes:");
    for (QuadLineNode node : currentLevel.getGraph().getNodes()) {
        System.out.println(" - Node: " + node);
        System.out.println("   Contenu: " + node.getCurrentContent());
    }

        return currentLevel;
    }

    public static Level getCurrentLevel() {
        return currentLevel;
    }
}
