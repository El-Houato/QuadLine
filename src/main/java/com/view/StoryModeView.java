package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.util.Observable;
import com.view.components.CustomButton;
import java.awt.*;

public class StoryModeView extends JPanel implements Observable{
    public StoryModeView(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Story Mode", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        CustomButton backButton = new CustomButton("Back to Menu");
        backButton.setPreferredSize(new Dimension(200, 50));
        backButton.addActionListener(e -> notifyObservers(this, GameMode.MAIN_SCREEN, "CHANGE_SCENE"));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(backButton);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
