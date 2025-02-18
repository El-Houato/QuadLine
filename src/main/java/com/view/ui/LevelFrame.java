package com.view.ui;

import com.controller.LevelPanelController;
import com.core.Level;

import javax.swing.*;

public class LevelFrame extends JFrame {
    public LevelFrame() {
        setTitle("QuadLine - Test Viewer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);

        Level level = new Level(5);
        level.createTestLevel();

        LevelPanel levelPanel = new LevelPanel(level);
        LevelPanelController levelPanelController = new LevelPanelController(levelPanel);
        add(levelPanel);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LevelFrame::new);
    }
}