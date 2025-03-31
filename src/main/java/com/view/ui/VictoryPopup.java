package com.view.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class VictoryPopup extends JDialog {
    private JButton retryButton;
    private JButton quitButton;

    public VictoryPopup(JFrame parent) {
        super(parent, "Victoire !", true);
        
        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0)); 
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(new Color(0, 0, 0,100));
                g2.fillRoundRect(5, 5, getWidth()-10, getHeight()-10, 30, 30);

                GradientPaint gradient = new GradientPaint(0, 0, new Color(80, 160, 220), getWidth(), getHeight(), new Color(30, 80, 130));
                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        mainPanel.setOpaque(false);
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel message = new JLabel("Bravo ! Niveau terminé !", SwingConstants.CENTER);
        message.setFont(new Font("Segoe UI", Font.BOLD, 22));
        message.setForeground(Color.WHITE);

        retryButton = createButton("Recommencer");
        quitButton = createButton("Retour au Menu");

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(retryButton);
        buttonPanel.add(quitButton);

        // Ajouter les composants au panneau principal
        mainPanel.add(message, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        animatePopup();

        // Configuration de la fenêtre
        setSize(400, 200);
        setLocationRelativeTo(parent);
    }

    // Création d'un bouton stylisé
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setBackground(new Color(60, 130, 200));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Effets au survol
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(80, 160, 220));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(60, 130, 200));
            }

            public void mousePressed(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(30, 80, 130));
            }

            public void mouseReleased(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(80, 160, 220));
            }
        });

        return button;
    }

    private void animatePopup() {
        Timer timer = new Timer(10, null);
        timer.addActionListener(e -> {
            float opacity = getOpacity();
            if (opacity < 1.0f) {
                setOpacity(Math.min(opacity + 0.05f, 1.0f));
            } else {
                timer.stop();
            }
        });

        setOpacity(0.0f);
        timer.start();
    }

    public void setRetryAction(ActionListener action) {
        retryButton.addActionListener(action);
    }

    public void setMenuAction(ActionListener action) {
        quitButton.addActionListener(action);
    }
}
