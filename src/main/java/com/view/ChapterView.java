package com.view;

import javax.imageio.ImageIO;
import javax.swing.*;

import com.core.LevelManager;
import com.model.SceneManager;
import com.util.Observable;
import com.util.json.JSONFileManager;
import com.view.components.CustomButton;
import com.view.components.GifPanel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class ChapterView extends JPanel implements Observable {
    private JLabel title;
    private GifPanel gifPanel;
    private int chapterId;
    private JButton rightButton;
    private JButton leftButton;
    private SceneManager manager;

    LevelManager levelManager = new LevelManager();

    public ChapterView(SceneManager manager, int chapterId) {
        this.manager = manager;
        this.chapterId = chapterId;

        setLayout(new BorderLayout());

        this.chapterId = this.manager.getCurrentChapter();
        // Définir le titre dynamique
        title = new JLabel("Chapter " + (this.chapterId + 1), JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        // Définir le background dynamique
        String backgroundPath = "assets/image/Chapter" + chapterId + "Background.gif";
        gifPanel = new GifPanel(backgroundPath);
        gifPanel.setLayout(new BorderLayout());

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
            throw new RuntimeException("Erreur de chargement des images des boutons du Mode histoire " + e);
        }

        int width = 50;
        int height = 50;

        // Redimensionner les images
        Image rightScaledImg = rightBtnImg.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        Image leftScaledImg = leftBtnImg.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        Image rightHoverScaledImg = rigthBtnHoverImg.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        Image leftHoverScaledImg = leftBtnHoverImg.getScaledInstance(width, height, Image.SCALE_SMOOTH);

        // Créer des icônes avec les images redimensionnées
        Icon rightIcon = new ImageIcon(rightScaledImg);
        Icon leftIcon = new ImageIcon(leftScaledImg);
        Icon rightHoverIcon = new ImageIcon(rightHoverScaledImg);
        Icon leftHoverIcon = new ImageIcon(leftHoverScaledImg);

        rightButton = new JButton(rightIcon);
        rightButton.setContentAreaFilled(false);
        rightButton.setBorderPainted(false);
        rightButton.setFocusPainted(false);
        rightButton.setOpaque(false);
        rightButton.putClientProperty("action", "NEXT_CHAPTER");
        rightButton.addActionListener(e -> notifyObservers(this, rightButton, "CHANGE_CHAPTER"));

        leftButton = new JButton(leftIcon);
        leftButton.setContentAreaFilled(false);
        leftButton.setBorderPainted(false);
        leftButton.setFocusPainted(false);
        leftButton.setOpaque(false);
        leftButton.putClientProperty("action", "PREVIOUS_CHAPTER");
        leftButton.addActionListener(e -> notifyObservers(this, leftButton, "CHANGE_CHAPTER"));

        rightButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                rightButton.setIcon(rightHoverIcon);
                rightButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                rightButton.setIcon(rightIcon);
                rightButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
        leftButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                leftButton.setIcon(leftHoverIcon);
                leftButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                leftButton.setIcon(leftIcon);
                leftButton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });

        // Panneau nord (titre)
        JPanel northPanel = new JPanel(new FlowLayout());
        northPanel.setOpaque(false);
        northPanel.add(leftButton);
        northPanel.add(title);
        northPanel.add(rightButton);
        gifPanel.add(northPanel, BorderLayout.NORTH);

        // Panneau sud (bouton retour)
        JPanel southPanel = new JPanel(new FlowLayout());
        southPanel.setOpaque(false);
        gifPanel.add(southPanel, BorderLayout.SOUTH);

        // Panneau central (boutons des niveaux)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Espacement entre les boutons
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        for (int i = 1; i <= 5; i++) {
            int levelNumber = i;    
            CustomButton levelButton = new CustomButton("Level " + i);
            levelButton.setPreferredSize(new Dimension(200, 50));

            levelButton.addActionListener(e -> {
                levelManager.loadLevel(levelNumber); 
                notifyObservers(this, levelButton, "SELECT_LEVEL");
            });

            gbc.gridy = i - 1;
            centerPanel.add(levelButton, gbc);
        }
        gifPanel.add(centerPanel, BorderLayout.CENTER);

        add(gifPanel);

        // Initial update of navigation buttons
        updateNavigationButtons();
    }

    public void updateChapter(int chapterId) {
        this.chapterId = chapterId;
        title.setText("Chapter " + (chapterId + 1));
        String backgroundPath = "assets/image/Chapter" + chapterId + "Background.gif";
        gifPanel.setImage(backgroundPath);
        revalidate();
        repaint();
        updateNavigationButtons();
    }

    public void updateNavigationButtons() {
        leftButton.setVisible(chapterId > 0);
        rightButton.setVisible(chapterId < this.manager.getChapterManager().getNumberOfChapters()-1);
    }
}