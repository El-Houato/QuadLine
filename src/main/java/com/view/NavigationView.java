package com.view;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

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

    private BufferedImage navBarBackground;

    private JPanel navContainer ;

    public NavigationView() {
        setLayout(new BorderLayout());
        setOpaque(false);

        try {
            navBarBackground = ImageIO.read(new File("assets/image/DefaultnavBar1.png"));
        } catch (IOException e) {
            throw new RuntimeException("Chargement de l'image de fond de la NavigationView a échoué.");
        }

        JPanel navigationBar = new JPanel(new GridBagLayout());
        navigationBar.setOpaque(false);

        navContainer = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (navBarBackground != null) {
                    g.drawImage(navBarBackground, 0, 0, getWidth(), getHeight(), this);
                } 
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
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        // Ajout des boutons au panneau
        gbc.gridx = 0;
        buttonPanel.add(new HoverWrapper(homeButton), gbc);

        gbc.gridx = 1;
        buttonPanel.add(new HoverWrapper(storyModeButton), gbc);

        gbc.gridx = 2;
        buttonPanel.add(new HoverWrapper(challengeModeButton), gbc);

        gbc.gridx = 3;
        buttonPanel.add(new HoverWrapper(survivalModeButton), gbc);

        gbc.gridx = 4;
        buttonPanel.add(new HoverWrapper(settingsButton), gbc);

        navigationBar.add(buttonPanel);
        this.add(navContainer, BorderLayout.SOUTH);
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

    @Override
    public void onThemeChanged(Theme theme){
        homeButton.setIcon(theme.getHomeButtonIconPath());
        storyModeButton.setIcon(theme.getStoryButtonIconPath());
        challengeModeButton.setIcon(theme.getChallengeButtonIconPath());
        survivalModeButton.setIcon(theme.getSurvivalButtonIconPath());
        settingsButton.setIcon(theme.getSettingsButtonIconPath());

        try {
            navBarBackground = ImageIO.read(new File(theme.getNavbarBackgroundPath()));
            navContainer.repaint();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private class HoverWrapper extends JPanel {
        private int offsetY = 0;
    
        public HoverWrapper(SVGButton button) {
            setLayout(new BorderLayout());
            setOpaque(false);
        
            add(button, BorderLayout.CENTER);
    
            // Hover animation
            MouseAdapter hoverEffect = new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    offsetY = -5;
                    repaint();
                }
    
                @Override
                public void mouseExited(MouseEvent e) {
                    offsetY = 0;
                    repaint();
                }
            };
            button.addMouseListener(hoverEffect);
        }
    
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.translate(0, offsetY); // effet flottant
            super.paintComponent(g2);
        }
    }
    

}
