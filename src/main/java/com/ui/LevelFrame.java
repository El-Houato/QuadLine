package com.ui;

import com.core.Level;

import javax.swing.*;


public class LevelFrame extends JFrame {
    public LevelFrame(Level level) {
        super("QuadLine - Niveau");

        LevelPanel levelPanel = new LevelPanel(level);
        this.add(levelPanel);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack(); // Ajuste la taille de la fenêtre selon le contenu
        this.setLocationRelativeTo(null); // Centre la fenêtre
        this.setVisible(true);
    }

    public static void main(String[] args) {
        Level level = new Level(5);
        level.createTestLevel();

        new LevelFrame(level);
    }
}
