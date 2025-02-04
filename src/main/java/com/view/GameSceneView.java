package com.view ;

import javax.swing.*;

import com.model.SceneManager;
import com.view.components.CustomButton;

import java.awt.*;

public class GameSceneView extends JPanel {
    public GameSceneView(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel label = new JLabel("Test Level", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 32));

        CustomButton backButton = new CustomButton("Back");
        backButton.setPreferredSize(new Dimension(200, 50));
        backButton.addActionListener( _ -> manager.showScene("MainMenu"));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(backButton);

        add(label, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
