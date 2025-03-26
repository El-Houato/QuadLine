package com.core;

public class TestLevel {
    public static void main(String[] args) {
        Level level = new Level(4);  // Niveau 3x3
        level.createLinkedTestLevel();  // Création du niveau de test
        level.display();  // Affichage des liaisons

        // level.execLinkedTest(level.getUndoRedoModel());  // Exécution du test
        level.display();
    }
}
