package com.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;
import com.util.ThemeObserver;
import com.util.theme.Theme;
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
        setBackground(new Color(30, 20, 10));

        JPanel navigationBar = new JPanel(new GridBagLayout());
        navigationBar.setOpaque(false);

        JPanel navContainer = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(50, 30, 20));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40); 
            }
        };
        navContainer.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        navContainer.setOpaque(false);
        navContainer.add(navigationBar, BorderLayout.CENTER);
        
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

        navigationBar.add(buttonPanel);
        this.add(navContainer, BorderLayout.SOUTH);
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
