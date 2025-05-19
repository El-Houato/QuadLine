package com.view;

import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.LevelManager;
import com.util.Observable;
import com.util.Observer;
import com.view.components.CustomButton;
import com.view.components.GifPanel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * <h1>ChapterView</h1>
 * <p>
 * The <b>ChapterView</b> class represents the UI for displaying a specific
 * chapter
 * in the game. It includes navigation buttons to switch between chapters, a
 * dynamic
 * background, and buttons to select levels within the chapter.
 * </p>
 * 
 * <h2>Features:</h2>
 * <ul>
 * <li>Dynamic chapter title and background.</li>
 * <li>Navigation buttons for switching between chapters.</li>
 * <li>Level selection buttons for the current chapter.</li>
 * </ul>
 * 
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * ChapterView chapterView = new ChapterView(0);
 * JFrame frame = new JFrame();
 * frame.add(chapterView);
 * frame.setSize(800, 600);
 * frame.setVisible(true);
 * </pre>
 * 
 * @author Ouahid HOUAT
 * @version 1.0
 */
public class ChapterView extends JPanel implements Observable {
    private JLabel title;
    private GifPanel gifPanel;
    private int chapterId;
    private JButton rightButton;
    private JButton leftButton;

    LevelManager levelManager = new LevelManager();

    private final List<Observer> observers = new ArrayList<>();

    /**
     * Constructs a new <b>ChapterView</b> for the specified chapter ID.
     * 
     * @param chapterId The ID of the chapter to display.
     */
    public ChapterView(int chapterId) {
        this.chapterId = chapterId;

        setLayout(new BorderLayout());

        // Set dynamic title
        title = new JLabel("Chapter " + (this.chapterId + 1), JLabel.CENTER);
        title.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        // Set dynamic background
        String backgroundPath = "assets/image/Chapter" + chapterId + "Background.gif";
        gifPanel = new GifPanel(backgroundPath);
        gifPanel.setLayout(new BorderLayout());

        // Load navigation button images
        BufferedImage rightBtnImg = null;
        BufferedImage leftBtnImg = null;
        BufferedImage rigthBtnHoverImg = null;
        BufferedImage leftBtnHoverImg = null;
        try {
            rightBtnImg = ImageIO.read(new File("assets/image/buttons/BlueRightArrow.png"));
            leftBtnImg = ImageIO.read(new File("assets/image/buttons/BlueLeftArrow.png"));
            rigthBtnHoverImg = ImageIO.read(new File("assets/image/buttons/GreenRightArrow.png"));
            leftBtnHoverImg = ImageIO.read(new File("assets/image/buttons/GreenLeftArrow.png"));
        } catch (Exception e) {
            throw new RuntimeException("Error loading navigation button images: " + e);
        }

        // Resize images and create icons
        int width = 50;
        int height = 50;
        Icon rightIcon = new ImageIcon(rightBtnImg.getScaledInstance(width, height, Image.SCALE_SMOOTH));
        Icon leftIcon = new ImageIcon(leftBtnImg.getScaledInstance(width, height, Image.SCALE_SMOOTH));
        Icon rightHoverIcon = new ImageIcon(rigthBtnHoverImg.getScaledInstance(width, height, Image.SCALE_SMOOTH));
        Icon leftHoverIcon = new ImageIcon(leftBtnHoverImg.getScaledInstance(width, height, Image.SCALE_SMOOTH));

        // Create navigation buttons
        rightButton = createNavigationButton(rightIcon, rightHoverIcon, "NEXT_CHAPTER");
        leftButton = createNavigationButton(leftIcon, leftHoverIcon, "PREVIOUS_CHAPTER");

        // Add navigation buttons to the north panel
        JPanel northPanel = new JPanel(new FlowLayout());
        northPanel.setOpaque(false);
        northPanel.add(leftButton);
        northPanel.add(title);
        northPanel.add(rightButton);
        gifPanel.add(northPanel, BorderLayout.NORTH);

        // Add level buttons to the center panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        addLevelButtons(centerPanel);
        gifPanel.add(centerPanel, BorderLayout.CENTER);

        add(gifPanel);

        // Initial update of navigation buttons
        updateNavigationButtons();
    }

    /**
     * Updates the chapter view to display a new chapter.
     * 
     * @param chapterId The ID of the new chapter to display.
     */
    public void updateChapter(int chapterId) {
        this.chapterId = chapterId;
        title.setText("Chapter " + (chapterId + 1));
        String backgroundPath = "assets/image/Chapter" + chapterId + "Background.gif";
        gifPanel.setImage(backgroundPath);
        revalidate();
        repaint();
        updateNavigationButtons();
    }

    /**
     * Updates the visibility of the navigation buttons based on the current
     * chapter.
     */
    private void updateNavigationButtons() {
        leftButton.setVisible(chapterId > 0);
        rightButton.setVisible(chapterId < 5);
    }

    /**
     * Adds level buttons to the specified panel.
     * 
     * @param centerPanel The panel to which the level buttons will be added.
     */
    private void addLevelButtons(JPanel centerPanel) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Spacing between buttons
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        for (int i = 1; i <= 5; i++) {
            int levelNumber = i;
            CustomButton levelButton = new CustomButton("Level " + levelNumber);
            levelButton.setPreferredSize(new Dimension(200, 50));
            // levelButton.putClientProperty("action", levelNumber);

            // levelButton.addActionListener(e -> notifyObservers(this, levelButton,
            // "LOAD_LEVEL"));

            gbc.gridy = i - 1;
            centerPanel.add(levelButton, gbc);
        }
    }

    /**
     * Creates a navigation button with hover effects.
     * 
     * @param icon      The default icon for the button.
     * @param hoverIcon The icon to display when the button is hovered.
     * @param action    The action associated with the button.
     * @return The created navigation button.
     */
    private JButton createNavigationButton(Icon icon, Icon hoverIcon, String action) {
        JButton button = new JButton(icon);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.putClientProperty("action", action);
        button.addActionListener(e -> notifyObservers(this, button, "CHANGE_CHAPTER"));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setIcon(hoverIcon);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setIcon(icon);
                button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });

        return button;
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }
}