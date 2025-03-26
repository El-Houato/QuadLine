package com.view;

import javax.swing.*;
import java.awt.*;

public class CustomPanel extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Efface l'ancien dessin avant de redessiner

        g.setColor(Color.RED);
        g.fillRect(20, 20, 100, 100); // Dessine un carré rouge
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Test PaintComponent");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        CustomPanel panel = new CustomPanel();
        frame.add(panel);

        frame.setVisible(true);
    }
}
