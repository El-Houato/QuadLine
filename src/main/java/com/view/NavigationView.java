package com.view;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.util.Observable;
import com.view.components.ImagePanel;
import com.view.components.SVGButton;

public class NavigationView extends JPanel implements Observable {

    public NavigationView(SceneManager manager) {
        setLayout(new BorderLayout());

        // Méthode pour changer le curseur
        MouseAdapter handCursorAdapter = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setCursor(Cursor.getDefaultCursor());
            }
        };

        // Bouton Home
        SVGButton homeButton = new SVGButton("assets/image/buttons/HomeButton.svg");
        homeButton.addActionListener(e -> notifyObservers(this, GameMode.MAIN_SCREEN, "CHANGE_GAMEMODE"));
        homeButton.addMouseListener(handCursorAdapter);

        // Bouton Story Mode
        SVGButton storyModeButton = new SVGButton("assets/image/buttons/StoryButton.svg");
        storyModeButton.addActionListener(e -> notifyObservers(this, GameMode.STORY_MODE, "CHANGE_GAMEMODE"));
        storyModeButton.addMouseListener(handCursorAdapter);

        // Bouton Challenge Mode
        SVGButton challengeModeButton = new SVGButton("assets/image/buttons/TrialButton.svg");
        challengeModeButton.addActionListener(e -> notifyObservers(this, GameMode.CHALLENGE_MODE, "CHANGE_GAMEMODE"));
        challengeModeButton.addMouseListener(handCursorAdapter);

        // Bouton Survival Mode
        SVGButton survivalModeButton = new SVGButton("assets/image/buttons/RushButton.svg");
        survivalModeButton.addActionListener(e -> notifyObservers(this, GameMode.SURVIVAL_MODE, "CHANGE_GAMEMODE"));
        survivalModeButton.addMouseListener(handCursorAdapter);

        // Bouton Multiplayer Mode
        SVGButton multiplayerModeButton = new SVGButton("assets/image/buttons/MultiButton.svg");
        multiplayerModeButton.addActionListener(e -> notifyObservers(this, GameMode.MULTIPLAYER_MODE, "CHANGE_GAMEMODE"));
        multiplayerModeButton.addMouseListener(handCursorAdapter);

        // Chargement de l'image de fond
        BufferedImage background = null;
        try {
            background = ImageIO.read(new File("assets/image/NavigationViewBackground.png"));
        } catch (Exception e) {
            throw new RuntimeException("Chargement de l'image de fond de la NavigationView a échoué.");
        }

        // Utilisation de ImagePanel pour l'image de fond
        ImagePanel imagePanel = new ImagePanel(background);
        imagePanel.setLayout(new BorderLayout());

        // Panneau des boutons
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        // Ajout des boutons au panneau
        gbc.gridx = 0;
        buttonPanel.add(homeButton, gbc);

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
