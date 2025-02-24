package com.view;

import javax.imageio.ImageIO;
import javax.swing.*;
import com.model.SceneManager;
import com.model.SceneManager.GameMode;
import com.util.Observable;
import com.view.components.CustomButton;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class StoryModeView extends JPanel implements Observable {
    public StoryModeView(SceneManager manager) {
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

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
            System.err.println("Erreur de chargement des images des boutons du Mode histoire " + e);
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

        JButton rightButton = new JButton(rightIcon);
        rightButton.setContentAreaFilled(false);
        rightButton.setBorderPainted(false);
        rightButton.setFocusPainted(false);
        rightButton.setOpaque(false);
        rightButton.putClientProperty("action", "NEXT_CHAPTER");
        rightButton.addActionListener(e-> notifyObservers(this, rightButton, "CHANGE_CHAPTER"));

        JButton leftButton = new JButton(leftIcon);
        leftButton.setContentAreaFilled(false);
        leftButton.setBorderPainted(false);
        leftButton.setFocusPainted(false);
        leftButton.setOpaque(false);
        leftButton.putClientProperty("action", "PREVIOUS_CHAPTER");
        leftButton.addActionListener(e-> notifyObservers(this, leftButton, "CHANGE_CHAPTER"));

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

        JLabel title = new JLabel("Chapter X", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        CustomButton backButton = new CustomButton("Back to Menu");
        backButton.setPreferredSize(new Dimension(200, 50));
        backButton.addActionListener(e -> notifyObservers(this, GameMode.MAIN_SCREEN, "CHANGE_SCENE"));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.add(backButton);

        topPanel.add(leftButton);
        topPanel.add(title);
        topPanel.add(rightButton);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
}
