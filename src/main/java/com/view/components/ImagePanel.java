package com.view.components;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JPanel;

public class ImagePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private Image image = null;

    public ImagePanel(Image image) {
        this.image = image;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            // Dessiner l'image à la taille du panneau
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }

    public void setBackgroundImage(Image image){
        this.image = image;
    }
}