package com.view ;

import javax.swing.*;

import com.model.SceneManager;

import java.awt.*;

public class GameScene extends JPanel {
    public GameScene(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel label = new JLabel("Test Level", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 32));

        JButton backButton = new JButton("Back");
        backButton.setPreferredSize(new Dimension(200, 50));
        backButton.addActionListener(e -> manager.showScene("MainMenu"));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(backButton);

        add(label, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
