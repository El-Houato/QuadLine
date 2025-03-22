package com.view.ui;

import com.controller.LevelPanelController;
import com.controller.MenuBarController;
import com.core.Level;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;

import javax.swing.*;

public class LevelFrame extends JFrame {
    public LevelFrame( Level level) {
        this.setTitle("QuadLine - Test Viewer");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize((int) (1920 * 0.6), (int) (1080 * 0.6));
        this.setLocationRelativeTo(null);

        LevelPanel levelPanel = new LevelPanel(level);
        // LevelPanelController levelPanelController = new LevelPanelController(levelPanel);
        // JPanel container = new JPanel(); 
        // container.add(levelPanel); 

        MenuBarView menu = new MenuBarView(level);
        MenuBarController menuController = new MenuBarController(menu, levelPanel);

        this.setLayout(new BorderLayout());
        this.add(levelPanel, BorderLayout.CENTER); 
        this.setVisible(true);
    }

    /*public static void main(String[] args) {
        SwingUtilities.invokeLater(LevelFrame::new);
    }*/
}