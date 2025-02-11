package com.ui;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;

import com.core.Level;

public class TileButtonListener extends MouseAdapter {
    private Level level;
    private TileButton button;

    public TileButtonListener(Level level, TileButton button) {
        this.level = level;
        this.button = button;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("Bouton cliqué : " + button.getI() + ", " + button.getJ());
        level.execTest(); // Simule un mouvement des segments
        button.setIcon(new ImageIcon(getClass().getResource("/images/moved.png"))); // Change l’image
    }
}
