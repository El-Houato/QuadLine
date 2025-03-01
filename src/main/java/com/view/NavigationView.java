package com.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.util.Observable;
import com.view.components.CustomButton;
import com.view.components.ImagePanel;
import com.view.components.SVGButton;

public class NavigationView extends JPanel implements Observable {

    public NavigationView(SceneManager manager) {
        setLayout(new BorderLayout());

        // Bouton Home avec SVG
        SVGButton homeButton = new SVGButton("assets/image/buttons/HomeButton.svg");
        homeButton.setPreferredSize(new Dimension(60, 60));
        homeButton.addActionListener(e -> notifyObservers(this, null, "GO_HOME"));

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

        // Chargement de l'image de fond
        BufferedImage background = null;
        try {
            background = ImageIO.read(new File("assets/image/NavigationViewBackground.png"));
        } catch (Exception e) {
            throw new RuntimeException("Chargement de l'image de fond de la NavigationView a échoué.");
        }

        // Utilisation de ImagePanel pour définir l'image de fond
        ImagePanel imagePanel = new ImagePanel(background);
        imagePanel.setLayout(new BorderLayout());

        // Panneau pour les boutons
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Espacement entre les boutons
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        // Ajout du bouton Home en premier
        gbc.gridx = 0;
        buttonPanel.add(homeButton, gbc);

        // Ajout des boutons des modes de jeu
        gbc.gridx = 1;
        buttonPanel.add(storyModeButton, gbc);

        gbc.gridx = 2;
        buttonPanel.add(challengeModeButton, gbc);

        gbc.gridx = 3;
        buttonPanel.add(survivalModeButton, gbc);

        gbc.gridx = 4;
        buttonPanel.add(multiplayerModeButton, gbc);

        // Ajout du panneau des boutons au centre de ImagePanel
        imagePanel.add(buttonPanel, BorderLayout.CENTER);

        // Ajout de ImagePanel à NavigationView
        this.add(imagePanel, BorderLayout.CENTER);
    }
}
