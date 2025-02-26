package com.view.ui;

import com.controller.LevelPanelController;
import com.core.Level;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;

import javax.swing.*;

public class LevelFrame extends JFrame {
    private final LevelPanelController levelPanelController ;

    public LevelFrame() {
        this.setTitle("QuadLine - Test Viewer");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 800);
        this.setLocationRelativeTo(null);

        Level level = new Level(5);
        level.createTestLevel();

        LevelPanel levelPanel = new LevelPanel(level);
        this.levelPanelController = new LevelPanelController(levelPanel);
        
        JPanel container = new JPanel(new GridBagLayout()); 
        container.add(levelPanel); 

        this.setLayout(new BorderLayout());
        this.add(container, BorderLayout.CENTER); 

        this.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LevelFrame::new);
    }
}