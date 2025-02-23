package com.controller;

import com.view.ui.LevelPanel;
import com.core.Level;
import com.core.graph.Node;
import com.core.segments.Segment;
import com.core.tiles.RotationTile;
import com.core.tiles.Tile;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class LevelPanelController implements KeyListener, MouseListener{
	private LevelPanel panel;
	
	public LevelPanelController(LevelPanel panel) {
		this.panel = panel;

		// for (int i = 0; i < panel.getButtons().length; i++) {
		// 	for (int j = 0; j < panel.getButtons()[i].length; j++) {
		// 		panel.getButtons()[i][j].addActionListener(this);
		// 	}
		// }
	}

	// @Override
	// public void actionPerformed(ActionEvent e) {
	// 	JButton clickedButton = (JButton) e.getSource(); 
    //     Tile tile = (Tile) clickedButton.getClientProperty("tile");

    // 	if (tile != null) {
    // 	    System.out.println("Button clicked: " + clickedButton.getActionCommand());
    // 	    System.out.println("Tile type: : " + tile.getType());

    // 	    if (tile instanceof RotationTile) {
    // 	        panel.rotateTile(clickedButton);
	// 			System.out.println("The image of the rotation tile turned!");
    // 	    }
    // 	}

	// 	panel.getLevel().execTest();
	// 	panel.refresh();
	// }

	@Override
	public void mouseClicked(MouseEvent e) {
		// Taille de la carte en colonnes et lignes
		int cols = panel.getLevel().getSize();
		int rows = panel.getLevel().getSize();
	
		// Calcul de la taille des tuiles
		int tileWidth = panel.getWidth() / cols;
		int tileHeight = panel.getHeight() / rows;
		int tileSize = Math.min(tileWidth, tileHeight);
	
		// Obtenez les insets (marges internes) du JFrame
		int offsetX = panel.getLocationOnScreen().x - panel.getLocationOnScreen().x;
		int offsetY = panel.getLocationOnScreen().y - panel.getLocationOnScreen().y;
	
		// Coordonnées ajustées
		int x = e.getX() - offsetX;
		int y = e.getY() - offsetY;
	
		// Vérification des limites
		if (x < 0 || y < 0 || x >= panel.getWidth() || y >= panel.getHeight()) {
			System.out.println("Clic hors zone");
			return; // Clic en dehors de la zone de jeu
		}
	
		// Conversion en indices de tuiles
		int tileX = x / tileSize;
		int tileY = y / tileSize;
	
		System.out.println("Tile clicked: x=" + tileX + ", y=" + tileY);
		// Logique du jeu
		for(int i = 0; i < panel.getTiles().length; i++) {
			for(int j = 0; j < panel.getTiles()[i].length; j++) {
				if (tileX == panel.getTiles()[i][j].getPoint().getX() && tileY == panel.getTiles()[i][j].getPoint().getY()) {
					Tile tile = panel.getTiles()[i][j].getTile();

    				if (tile != null) {
    				    System.out.println("Tile clicked: " + panel.getTiles()[i][j].getPos());
    				    System.out.println("Tile type: : " + tile.getType());
					
    				    if (tile instanceof RotationTile) {
    				        panel.rotateTile(panel.getTiles()[i][j]);
							System.out.println("The image of the rotation tile turned!");
    				    }
    				}
				
					panel.getLevel().execTest();
					panel.refresh();
				}
			}
		}

	}

	@Override
	public void mousePressed(MouseEvent e) {}

	@Override
	public void mouseReleased(MouseEvent e) {}

	@Override
	public void mouseEntered(MouseEvent e) {}

	@Override
	public void mouseExited(MouseEvent e) {}

	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyPressed(KeyEvent e) {}

	@Override
	public void keyReleased(KeyEvent e) {}
}
