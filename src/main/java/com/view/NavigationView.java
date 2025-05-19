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
 * @author Marc YOUNAN
 * @version 2.6
 */
public class NavigationView extends JPanel implements Observable, ThemeObserver {
    private final List<Observer> observers = new ArrayList<>();

    private SVGButton homeButton;
    // private SVGButton storyModeButton;
    private SVGButton challengeModeButton;
    private SVGButton survivalModeButton;
    private SVGButton settingsButton;
    private SVGButton levelEditorButton;

    private BufferedImage navBarBackground;

    private JPanel navContainer;

    public NavigationView() {
        setLayout(new BorderLayout());
        setOpaque(false);

        try {
            navBarBackground = ImageIO.read(new File("assets/image/DefaultnavBar.png"));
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
        homeButton = createButton(
                "assets/image/buttons/HomeButton.svg",
                GameState.TITLE_SCREEN,
                handCursorAdapter);
        /*
         * storyModeButton = createButton(
         * "assets/image/buttons/StoryButton.svg",
         * GameState.STORY_MODE,
         * handCursorAdapter);
         */
        challengeModeButton = createButton(
                "assets/image/buttons/TrialButton.svg",
                GameState.CHALLENGE_MODE,
                handCursorAdapter);
        survivalModeButton = createButton(
                "assets/image/buttons/RushButton.svg",
                GameState.SURVIVAL_MODE,
                handCursorAdapter);
        settingsButton = createButton(
                "assets/image/buttons/SettingsButton.svg",
                GameState.SETTINGS_STATE,
                handCursorAdapter);

        levelEditorButton = createButton(
                "assets/image/buttons/CreativeButton.svg",
                GameState.LEVEL_EDITOR_MODE,
                handCursorAdapter);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 0;

        // Add buttons to the panel
        gbc.gridx = 0;
        buttonPanel.add(new HoverWrapper(homeButton), gbc);

        // gbc.gridx = 1;
        // buttonPanel.add(new HoverWrapper(storyModeButton), gbc); storyMode button
        // removed

        gbc.gridx = 1;
        buttonPanel.add(new HoverWrapper(challengeModeButton), gbc);

        gbc.gridx = 2;
        buttonPanel.add(new HoverWrapper(survivalModeButton), gbc);

        gbc.gridx = 3;
        buttonPanel.add(new HoverWrapper(levelEditorButton), gbc);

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
        // storyModeButton.setIcon(theme.getStoryButtonIconPath());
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

    /**
     * A wrapper panel that adds a hover effect to an {@link SVGButton}, creating a
     * floating animation.
     * When the mouse enters the button area, the button shifts upwards slightly to
     * indicate interactivity.
     * When the mouse exits, it returns to its original position.
     * 
     * @author Marc Younan
     */
    private class HoverWrapper extends JPanel {
        private int offsetY = 0;

        /**
         * Constructs a HoverWrapper around the specified {@code SVGButton}.
         * The wrapper adds a mouse listener to apply a vertical translation on hover.
         *
         * @param button the SVGButton to wrap and apply the hover animation to
         */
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

        /**
         * Paints the component with a vertical offset if the mouse is hovering,
         * creating a "floating" animation effect.
         *
         * @param g the {@code Graphics} object to protect
         */
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.translate(0, offsetY); // Floating effect
            super.paintComponent(g2);
        }
    }
}
