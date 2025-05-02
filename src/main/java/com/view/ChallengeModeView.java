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

/**
 * <h1>ChallengeModeView</h1>
 * <p>
 * The <b>ChallengeModeView</b> class represents the UI for the challenge mode
 * of the game.
 * It displays a paginated list of levels, allowing users to navigate between
 * pages
 * and select levels to play.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Displays levels in a grid format with pagination.</li>
 * <li>Customizable navigation buttons for switching pages.</li>
 * <li>Supports dynamic theme changes.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * ChallengeModeView challengeModeView = new ChallengeModeView();
 * JFrame frame = new JFrame();
 * frame.add(challengeModeView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class ChallengeModeView extends JPanel implements Observable, ThemeObserver {
    private final int NUMBER_OF_LEVELS = 100; // Total number of levels
    private final int LEVELS_PER_PAGE = 20; // Levels per page
    private final int LEVELS_PER_ROW = 5; // Levels per row
    private int currentPage = 0; // Current page index
    private JPanel centerPanel; // Panel to hold level buttons
    private JButton prevButton; // Button to go to the previous page
    private JButton nextButton; // Button to go to the next page

    private final List<Observer> observers = new ArrayList<>();

    /**
     * Constructs a new <b>ChallengeModeView</b> and initializes its components.
     */
    public ChallengeModeView() {
        setLayout(new BorderLayout());

        // Create the center panel with level buttons
        BufferedImage background = null;
        try {
            background = ImageIO.read(new File("assets/image/DefaultBackground.png"));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load the background image for ChallengeModeView.");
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

    /**
     * Displays the previous page of levels.
     */
    public void showPreviousPage() {
        if (currentPage > 0) {
            currentPage--;
            animatePageTransition(-1);
            updateNavigationButtons();
        }
    }

    /**
     * Displays the next page of levels.
     */
    public void showNextPage() {
        int totalPages = (int) Math.ceil((double) NUMBER_OF_LEVELS / LEVELS_PER_PAGE);
        if (currentPage < totalPages - 1) {
            currentPage++;
            animatePageTransition(1);
            updateNavigationButtons();
        }
    }

    /**
     * Animates the transition between pages.
     * 
     * @param direction The direction of the transition (-1 for previous, 1 for
     *                  next).
     */
    private void animatePageTransition(int direction) {
        int animationDuration = 500; // Animation duration in milliseconds
        int framesPerSecond = 60; // Frames per second for the animation
        int totalFrames = animationDuration * framesPerSecond / 1000;
        int frameDelay = 1000 / framesPerSecond; // Delay between frames in milliseconds

        int startX = centerPanel.getX();
        int targetX = direction == 1 ? -getWidth() : getWidth(); // Transition direction

        Timer timer = new Timer(frameDelay, new ActionListener() {
            int frame = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (frame < totalFrames) {
                    double progress = (double) frame / totalFrames;
                    double easedProgress = easeInOutQuad(progress); // Apply easing function
                    int newX = startX + (int) (easedProgress * (targetX - startX));
                    centerPanel.setLocation(newX, centerPanel.getY());
                    frame++;
                } else {
                    ((Timer) e.getSource()).stop();
                    centerPanel.setLocation(0, 0); // Reset position after animation
                    updateLevelButtons(); // Update buttons after transition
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

    /**
     * Updates the level buttons displayed on the current page.
     */
    private void updateLevelButtons() {
        centerPanel.removeAll(); // Clear existing buttons

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        int startLevel = currentPage * LEVELS_PER_PAGE;
        int endLevel = Math.min(startLevel + LEVELS_PER_PAGE, NUMBER_OF_LEVELS);

        for (int i = startLevel; i < endLevel; i++) {
            int levelNumber = i+1;
            CustomButton button = new CustomButton("" + (levelNumber));
            button.setPreferredSize(new Dimension(80, 80));
            button.putClientProperty("action", (levelNumber));
            button.addActionListener(e -> notifyObservers(this, button, "LOAD_LEVEL"));

            gbc.gridx = (i - startLevel) % LEVELS_PER_ROW;
            gbc.gridy = (i - startLevel) / LEVELS_PER_ROW;
            centerPanel.add(button, gbc);
        }
        centerPanel.revalidate();
        centerPanel.repaint();
    }

    /**
     * Updates the visibility of the navigation buttons based on the current page.
     */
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
        Component comp = this.getComponent(0);
        if (comp instanceof ImagePanel) {
            ImagePanel imagePanel = (ImagePanel) comp;
            imagePanel.setBackgroundImage(newTheme.getBackgroundImage());
        }

        Component northComponent = ((BorderLayout) getLayout()).getLayoutComponent(BorderLayout.NORTH);
        if (northComponent instanceof JLabel) {
            JLabel titleJLabel = (JLabel) northComponent;
            titleJLabel.setForeground(newTheme.getTitleColor());
            titleJLabel.setFont(newTheme.getTitleFont());
        }

        prevButton.setIcon(newTheme.getPrevButtonIcon());
        nextButton.setIcon(newTheme.getNextButtonIcon());

        revalidate();
        repaint();
    }
}