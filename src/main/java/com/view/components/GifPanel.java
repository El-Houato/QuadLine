package com.view.components;
import javax.swing.*;
import java.awt.*;

public class GifPanel extends JPanel {
    private ImageIcon backgroundGif;

    public GifPanel(String gifPath) {

        backgroundGif = new ImageIcon(gifPath);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundGif.getImage(), 0, 0, getWidth(), getHeight(), this);
    }
}
