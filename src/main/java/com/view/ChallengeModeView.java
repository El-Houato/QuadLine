package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.view.components.CustomButton;
import java.awt.*;

public class ChallengeModeView extends JPanel {
    public ChallengeModeView(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Challenge Mode", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        CustomButton backButton = new CustomButton("Back to Menu");
        backButton.setPreferredSize(new Dimension(200, 50));
        // backButton.addActionListener(e -> manager.showScene("MainMenu"));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(backButton);

        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
