package com.view ;

import javax.swing.*;

import com.model.SceneManager;
import com.view.components.CustomButton;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenuView extends JPanel {
    public MainMenuView(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("QuadLine Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        
        CustomButton startButton = new CustomButton ("Start");
        startButton.setPreferredSize(new Dimension(200, 50));
        startButton.addActionListener(e -> manager.showScene("GameScene"));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(startButton);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
