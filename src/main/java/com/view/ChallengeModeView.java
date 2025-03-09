package com.view;

import javax.swing.*;
import com.model.SceneManager;
import com.util.Observable;
import com.view.components.CustomButton;
import com.view.components.CustomScrollBarUI;

import java.awt.*;

public class ChallengeModeView extends JPanel implements Observable {

    private final int NUMBER_OF_LEVELS = 100;

    public ChallengeModeView(SceneManager manager) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Challenge Mode", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        JPanel centerPanel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        for (int i = 0; i < NUMBER_OF_LEVELS; i++) {
            CustomButton button = new CustomButton("Level " + (i + 1));
            button.putClientProperty("action", "LEVEL_" + (i + 1));
            button.addActionListener(e -> notifyObservers(this, button, "CHANGE_LEVEL"));
            gbc.gridx = i % 5;
            gbc.gridy = i / 5;
            centerPanel.add(button, gbc);
        }

        JScrollPane scrollPane = new JScrollPane(centerPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        // Personnalisation de la scroll bar
        scrollPane.getVerticalScrollBar().setUI(new CustomScrollBarUI());
        scrollPane.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0)); // Barre fine

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

    }
}
