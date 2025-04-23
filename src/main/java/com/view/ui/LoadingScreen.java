package com.view.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicProgressBarUI;

import com.view.components.GifPanel;

public class LoadingScreen extends JPanel {

    private JPanel southPanel;
    private JProgressBar progressBar;
    private GifPanel gifPanel;
    private JLabel progressLabel;

    public LoadingScreen() {
        super();
        setLayout(new BorderLayout());
        setBackground(new Color(30, 30, 40));

        initComponents();
        setupStyling();
    }

    private void initComponents() {
        // Panel central avec GIF animé
        this.gifPanel = new GifPanel("assets/image/loading.gif");

        // Panel inférieur avec barre de progression
        this.southPanel = new JPanel(new BorderLayout());
        southPanel.setBackground(new Color(40, 40, 50));
        southPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 30, 50));

        // Barre de progression
        this.progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(false);

        // Label pour le pourcentage
        this.progressLabel = new JLabel("0%", SwingConstants.CENTER);
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        progressLabel.setForeground(Color.WHITE);

        // Assemblage des composants
        JPanel progressContainer = new JPanel(new BorderLayout());
        progressContainer.setBackground(new Color(40, 40, 50));
        progressContainer.add(progressBar, BorderLayout.CENTER);
        progressContainer.add(progressLabel, BorderLayout.EAST);
        progressLabel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        southPanel.add(progressContainer, BorderLayout.CENTER);

        add(gifPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
    }

    private void setupStyling() {
        // Style personnalisé pour la progress bar
        progressBar.setUI(new BasicProgressBarUI() {
            @Override
            protected void paintDeterminate(Graphics g, JComponent c) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fond
                g2d.setColor(new Color(60, 60, 70));
                g2d.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 10, 10);

                // Progression
                int width = (int) (c.getWidth() * getProgress() / 100f);
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(80, 160, 255),
                        width, 0, new Color(100, 180, 255));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, width, c.getHeight(), 10, 10);

                // Bordure
                g2d.setColor(new Color(100, 100, 120));
                g2d.drawRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 10, 10);

                g2d.dispose();
            }
        });

        progressBar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        progressBar.setPreferredSize(new Dimension(0, 20));
    }

    // Méthodes pour contrôler la progression
    public void setProgress(int value) {
        progressBar.setValue(value);
        progressLabel.setText(value + "%");
    }

    public void setIndeterminate(boolean indeterminate) {
        progressBar.setIndeterminate(indeterminate);
        progressLabel.setText(indeterminate ? "Loading..." : progressBar.getValue() + "%");
    }

    public void setMessage(String message) {
        if (message != null) {
            JLabel messageLabel = new JLabel(message, SwingConstants.CENTER);
            messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            messageLabel.setForeground(new Color(180, 180, 180));
            southPanel.add(messageLabel, BorderLayout.NORTH);
        }
    }

    public int getProgress() {
        return this.progressBar.getValue();
    }

}