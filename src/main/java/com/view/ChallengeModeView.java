package com.view;

import javax.imageio.ImageIO;
import javax.swing.*;

import com.util.Observable;
import com.util.Observer;
import com.util.ThemeObserver;
import com.util.theme.Theme;
import com.view.components.CustomButton;
import com.view.components.ImagePanel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ChallengeModeView extends JPanel implements Observable, ThemeObserver {
    private final int NUMBER_OF_LEVELS = 100; // Total number of levels
    private final int LEVELS_PER_PAGE = 20; // Levels per page
    private final int LEVELS_PER_ROW = 5; // Levels per row
    private int currentPage = 0; // Current page index
    private JPanel centerPanel; // Panel to hold level buttons
    private JButton prevButton; // Button to go to the previous page
    private JButton nextButton; // Button to go to the next page

    private final List<Observer> observers = new ArrayList<>();

    public ChallengeModeView() {
        setLayout(new BorderLayout());

        // Create the center panel with level buttons
        BufferedImage background = null;
        try {
            background = ImageIO.read(new File("assets/image/blackCubeBackground.jpg"));
        } catch (Exception e) {
            throw new RuntimeException("Chargement de l'image de fond de la NavigationView a échoué.");
        }
        ImagePanel mainPanel = new ImagePanel(background);
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        JLabel title = new JLabel("Challenge Mode", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        // Add title and center panel to the main panel
        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Create and add navigation buttons
        Icon prevIcon = new ImageIcon("assets/image/buttons/leftArrow.png");
        prevIcon = new ImageIcon(((ImageIcon) prevIcon).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));

        Icon nextIcon = new ImageIcon("assets/image/buttons/rightArrow.png");
        nextIcon = new ImageIcon(((ImageIcon) nextIcon).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));

        prevButton = new JButton(prevIcon);
        prevButton.setPreferredSize(new Dimension(50, 50));
        prevButton.setBorderPainted(false);
        prevButton.setContentAreaFilled(false);
        prevButton.putClientProperty("action", "SHOW_PREVIOUS_PAGE");
        prevButton.addActionListener(e -> notifyObservers(this, prevButton, "UPDATE_PAGE"));

        nextButton = new JButton(nextIcon);
        nextButton.setPreferredSize(new Dimension(50, 50));
        nextButton.setBorderPainted(false);
        nextButton.setContentAreaFilled(false);
        nextButton.putClientProperty("action", "SHOW_NEXT_PAGE");
        nextButton.addActionListener(e -> notifyObservers(this, nextButton, "UPDATE_PAGE"));

        prevButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        nextButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setOpaque(false);

        GridBagConstraints leftGbc = new GridBagConstraints();
        leftGbc.gridx = 0;
        leftGbc.gridy = 0;
        leftGbc.weighty = 1;
        leftGbc.anchor = GridBagConstraints.CENTER;
        leftPanel.add(prevButton, leftGbc);

        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setOpaque(false);
        GridBagConstraints rightGbc = new GridBagConstraints();
        rightGbc.gridx = 0;
        rightGbc.gridy = 0;
        rightGbc.weighty = 1;
        rightGbc.anchor = GridBagConstraints.CENTER;
        rightPanel.add(nextButton, rightGbc);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.EAST);

        // Load the first page
        updateLevelButtons();
        updateNavigationButtons();
    }

    public void showPreviousPage() {
        if (currentPage > 0) {
            currentPage--;
            animatePageTransition(-1);
            updateNavigationButtons();
        }
    }

    public void showNextPage() {
        int totalPages = (int) Math.ceil((double) NUMBER_OF_LEVELS / LEVELS_PER_PAGE);
        if (currentPage < totalPages - 1) {
            currentPage++;
            animatePageTransition(1);
            updateNavigationButtons();
        }
    }

    private void animatePageTransition(int direction) {
        int animationDuration = 500; // Augmentez cette valeur pour ralentir l'animation (en millisecondes)
        int framesPerSecond = 60; // Frames par seconde pour l'animation
        int totalFrames = animationDuration * framesPerSecond / 1000;
        int frameDelay = 1000 / framesPerSecond; // Délai entre chaque frame en millisecondes

        int startX = centerPanel.getX();
        int targetX = direction == 1 ? -getWidth() : getWidth(); // Inverser le sens de la transition

        Timer timer = new Timer(frameDelay, new ActionListener() {
            int frame = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (frame < totalFrames) {
                    // Utilisation d'une fonction d'easing pour une transition fluide
                    double progress = (double) frame / totalFrames;
                    double easedProgress = easeInOutQuad(progress); // Appliquer la fonction d'easing
                    int newX = startX + (int) (easedProgress * (targetX - startX));
                    centerPanel.setLocation(newX, centerPanel.getY());
                    frame++;
                } else {
                    ((Timer) e.getSource()).stop();
                    centerPanel.setLocation(0, 0); // Réinitialiser la position après l'animation
                    updateLevelButtons(); // Mettre à jour les boutons après la transition
                }
            }
        });
        timer.start();
    }

    /**
     * Easing function for smooth transitions (quadratic easing in and out).
     *
     * @param t Progress (0 to 1).
     * @return Eased progress.
     */
    private double easeInOutQuad(double t) {
        if (t < 0.5) {
            return 2 * t * t;
        } else {
            return -1 + (4 - 2 * t) * t;
        }
    }

    private void updateLevelButtons() {
        centerPanel.removeAll(); // Clear existing buttons

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        int startLevel = currentPage * LEVELS_PER_PAGE;
        int endLevel = Math.min(startLevel + LEVELS_PER_PAGE, NUMBER_OF_LEVELS);

        for (int i = startLevel; i < endLevel; i++) {
            CustomButton button = new CustomButton("" + (i + 1));
            button.setPreferredSize(new Dimension(80, 80));
            button.putClientProperty("action", "LEVEL_" + (i + 1));
            button.addActionListener(e -> notifyObservers(this, button, "CHANGE_LEVEL"));
            gbc.gridx = (i - startLevel) % LEVELS_PER_ROW;
            gbc.gridy = (i - startLevel) / LEVELS_PER_ROW;
            centerPanel.add(button, gbc);
        }
        centerPanel.revalidate();
        centerPanel.repaint();
    }

    private void updateNavigationButtons() {
        int totalPages = (int) Math.ceil((double) NUMBER_OF_LEVELS / LEVELS_PER_PAGE);
        prevButton.setVisible(currentPage > 0);
        nextButton.setVisible(currentPage < totalPages - 1);
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        System.out.println("ChallemgeModeView");
        if (this.getComponent(0) instanceof ImagePanel imagePanel) {
            imagePanel.setBackgroundImage(newTheme.getBackgroundImage()); 
        }

        Component northComponent = ((BorderLayout) getLayout()).getLayoutComponent(BorderLayout.NORTH);
        if (northComponent instanceof JLabel titleLabel) {
            titleLabel.setForeground(newTheme.getTitleColor());
            titleLabel.setFont(newTheme.getTitleFont());
        }

        prevButton.setIcon(newTheme.getPrevButtonIcon());
        nextButton.setIcon(newTheme.getNextButtonIcon());

        for (Component comp : centerPanel.getComponents()) {
            if (comp instanceof CustomButton button) {
                button.setBackground(newTheme.getButtonColor());
                button.setForeground(newTheme.getButtonTextColor());
                button.setFont(newTheme.getButtonFont());
            }
        }

        revalidate();
        repaint();
    }

}