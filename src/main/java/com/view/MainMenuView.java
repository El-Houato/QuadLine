package com.view;

import javax.swing.*;

import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.util.Observable;
import com.view.components.CustomButton;

import java.awt.*;

public class MainMenuView extends JPanel implements Observable {

    public MainMenuView(SceneManager manager) {
        setLayout(new BorderLayout());

        // Titre du jeu
        JLabel title = new JLabel("QuadLine Game", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        // Panneau central pour les boutons
        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Espacement entre les boutons
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // Boutons pour les différents modes de jeu
        CustomButton storyModeButton = new CustomButton("Story Mode");
        storyModeButton.setPreferredSize(new Dimension(200, 50));
        storyModeButton.addActionListener(e -> notifyObservers(this, GameMode.STORY_MODE, "CHANGE_SCENE"));

        CustomButton challengeModeButton = new CustomButton("Challenge Mode");
        challengeModeButton.setPreferredSize(new Dimension(200, 50));
        challengeModeButton.addActionListener(e -> notifyObservers(this, GameMode.CHALLENGE_MODE, "CHANGE_SCENE"));

        CustomButton survivalModeButton = new CustomButton("Survival Mode");
        survivalModeButton.setPreferredSize(new Dimension(200, 50));
        survivalModeButton.addActionListener(e -> notifyObservers(this, GameMode.SURVIVAL_MODE, "CHANGE_SCENE"));

        CustomButton multiplayerModeButton = new CustomButton("Multiplayer Mode");
        multiplayerModeButton.setPreferredSize(new Dimension(200, 50));
        multiplayerModeButton.addActionListener(e -> notifyObservers(this, GameMode.MULTIPLAYER_MODE, "CHANGE_SCENE"));

        // Ajout des boutons au panneau central
        gbc.gridy = 0;
        centerPanel.add(storyModeButton, gbc);

        gbc.gridy = 1;
        centerPanel.add(challengeModeButton, gbc);

        gbc.gridy = 2;
        centerPanel.add(survivalModeButton, gbc);

        gbc.gridy = 3;
        centerPanel.add(multiplayerModeButton, gbc);

        // Ajout des composants au panneau principal
        add(title, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

}
