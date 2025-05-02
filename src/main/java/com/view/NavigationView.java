package com.view;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import com.GameEngine.GameState;
import com.util.Observable;
import com.util.Observer;
import com.util.ThemeObserver;
import com.util.theme.Theme;
import com.view.components.SVGButton;

/**
 * <h1>NavigationView</h1>
 * <p>
 * The <b>NavigationView</b> class represents the navigation bar of the game.
 * It provides buttons for navigating between different game states, such as
 * the home screen, story mode, challenge mode, survival mode, and settings.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Customizable navigation bar with hover effects.</li>
 * <li>Implements the <code>Observable</code> interface to notify observers of
 * state changes.</li>
 * <li>Implements the <code>ThemeObserver</code> interface to update button
 * icons based on the current theme.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * NavigationView navigationView = new NavigationView();
 * JFrame frame = new JFrame();
 * frame.add(navigationView, BorderLayout.SOUTH);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class NavigationView extends JPanel implements Observable, ThemeObserver {
    private final List<Observer> observers = new ArrayList<>();

    private SVGButton homeButton;
    private SVGButton storyModeButton;
    private SVGButton challengeModeButton;
    private SVGButton survivalModeButton;
    private SVGButton settingsButton;

    /**
     * Constructs a new <b>NavigationView</b> and initializes its components.
     */
    public NavigationView() {
        setLayout(new BorderLayout());
        setBackground(new Color(30, 20, 10));

        // Navigation bar container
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

        // Mouse adapter for hover effects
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

        // Initialize buttons
        homeButton = createButton("assets/image/buttons/HomeButton.svg", GameState.TITLE_SCREEN, handCursorAdapter);
        storyModeButton = createButton("assets/image/buttons/StoryButton.svg", GameState.STORY_MODE, handCursorAdapter);
        challengeModeButton = createButton("assets/image/buttons/TrialButton.svg", GameState.CHALLENGE_MODE,
                handCursorAdapter);
        survivalModeButton = createButton("assets/image/buttons/RushButton.svg", GameState.SURVIVAL_MODE,
                handCursorAdapter);
        settingsButton = createButton("assets/image/buttons/SettingsButton.svg", GameState.SETTINGS_STATE,
                handCursorAdapter);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        // Add buttons to the panel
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

    /**
     * Creates an SVG button with the specified icon and action.
     * 
     * @param iconPath          The path to the button's icon.
     * @param gameState         The game state to notify observers about when the
     *                          button is clicked.
     * @param handCursorAdapter The mouse adapter for hover effects.
     * @return The created SVGButton.
     */
    private SVGButton createButton(String iconPath, GameState gameState, MouseAdapter handCursorAdapter) {
        SVGButton button = new SVGButton(iconPath);
        button.addActionListener(e -> notifyObservers(this, gameState, "CHANGE_GAMESTATE"));
        button.addMouseListener(handCursorAdapter);
        return button;
    }

    /**
     * Retrieves the list of observers registered to this observable object.
     * 
     * @return A list of observers.
     */
    @Override
    public List<Observer> getObservers() {
        return observers;
    }

    /**
     * Updates the button icons when the theme changes.
     * 
     * @param theme The new theme to apply.
     */
    @Override
    public void onThemeChanged(Theme theme) {
        homeButton.setIcon(theme.getHomeButtonIconPath());
        storyModeButton.setIcon(theme.getStoryButtonIconPath());
        challengeModeButton.setIcon(theme.getChallengeButtonIconPath());
        survivalModeButton.setIcon(theme.getSurvivalButtonIconPath());
        settingsButton.setIcon(theme.getSettingsButtonIconPath());
    }

    /**
     * A wrapper class for buttons to add hover effects.
     */
    private class HoverWrapper extends JPanel {
        private int offsetY = 0;

        public HoverWrapper(SVGButton button) {
            setLayout(new BorderLayout());
            setOpaque(false);
            setBorder(BorderFactory.createLineBorder(new Color(100, 70, 50), 2, false));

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
            g2.translate(0, offsetY); // Floating effect
            super.paintComponent(g2);
        }
    }
}