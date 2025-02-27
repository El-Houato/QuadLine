package com.view.components;

import javax.swing.*;
import java.awt.*;

public class GifPanel extends JPanel {
    private ImageIcon backgroundGif;

    public GifPanel(String gifPath) {
        try {
            backgroundGif = new ImageIcon(gifPath);
        } catch (Exception e) {
            throw new RuntimeException("Erreur de chargement du gif " + e);
        }

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundGif.getImage(), 0, 0, getWidth(), getHeight(), this);
    }

    public void setImage(String backgroundPath) {
        backgroundGif = new ImageIcon(backgroundPath);
        repaint();
    }
}
