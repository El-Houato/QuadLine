package com.view;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;
import com.util.ThemeObserver;
import com.util.theme.Theme;
import com.view.components.ImagePanel;
import com.view.components.SVGButton;

public class NavigationView extends JPanel implements Observable, ThemeObserver {
    private final List<Observer> observers = new ArrayList<>();

    private SVGButton homeButton;
    private SVGButton storyModeButton;
    private SVGButton challengeModeButton;
    private SVGButton survivalModeButton;
    private SVGButton settingsButton;

    public NavigationView() {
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
        homeButton = new SVGButton("assets/image/buttons/HomeButton.svg");
        homeButton.addActionListener(e -> notifyObservers(this, GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));
        homeButton.addMouseListener(handCursorAdapter);

        // Bouton Story Mode
        storyModeButton = new SVGButton("assets/image/buttons/StoryButton.svg");
        storyModeButton.addActionListener(e -> notifyObservers(this, GameState.STORY_MODE, "CHANGE_GAMESTATE"));
        storyModeButton.addMouseListener(handCursorAdapter);

        // Bouton Challenge Mode
        challengeModeButton = new SVGButton("assets/image/buttons/TrialButton.svg");
        challengeModeButton.addActionListener(e -> notifyObservers(this, GameState.CHALLENGE_MODE, "CHANGE_GAMESTATE"));
        challengeModeButton.addMouseListener(handCursorAdapter);

        // Bouton Survival Mode
        survivalModeButton = new SVGButton("assets/image/buttons/RushButton.svg");
        survivalModeButton.addActionListener(e -> notifyObservers(this, GameState.SURVIVAL_MODE, "CHANGE_GAMESTATE"));
        survivalModeButton.addMouseListener(handCursorAdapter);

        // Bouton Settings
        settingsButton = new SVGButton("assets/image/buttons/SettingsButton.svg");
        settingsButton
                .addActionListener(e -> notifyObservers(this, GameState.SETTINGS_STATE, "CHANGE_GAMESTATE"));
        settingsButton.addMouseListener(handCursorAdapter);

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
        buttonPanel.add(settingsButton, gbc);

        // Ajout du panneau des boutons au centre de ImagePanel
        imagePanel.add(buttonPanel, BorderLayout.CENTER);

        // Ajout de ImagePanel à NavigationView
        this.add(imagePanel, BorderLayout.CENTER);
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

    @Override
    public void onThemeChanged(Theme theme){
        homeButton.setIcon(theme.getPrevButtonIcon());
        storyModeButton.setIcon(theme.getNextButtonIcon());
        challengeModeButton.setIcon(theme.getNextButtonIcon());
        survivalModeButton.setIcon(theme.getNextButtonIcon());
        settingsButton.setIcon(theme.getNextButtonIcon());
    }
}
