package com.controller;

import com.view.ui.LevelPanel;
import com.view.ui.TileModel;
import com.core.Level;
import com.core.graph.Node;
import com.core.segments.Segment;
import com.core.tiles.RotationTile;
import com.core.tiles.Tile;

import javax.swing.*;

import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseAdapter;

public class LevelPanelController {
	private LevelPanel panel;
	
	public LevelPanelController(LevelPanel panel) {
		this.panel = panel;
		addClickListeners();
		// for (int i = 0; i < panel.getCells().length; i++) {
		// 	for (int j = 0; j < panel.getCells()[i].length; j++) {
		// 		panel.getCells()[i][j].addMouseListener(this);
		// 	}
		// }
	}

	private void addClickListeners() {
        JPanel[][] cells = panel.getCells();
        
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                final int x = i * 2; // Coordonnée X de la grille
                final int y = j * 2; // Coordonnée Y de la grille
                final TileModel tile = panel.getTiles()[i][j];
				final JPanel cell= cells[i][j];
                
                cells[i][j].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        System.out.println("Cell clicked at: (" + x + ", " + y + ")");
                        if (tile != null) {
                            System.out.println("Tile position: " + tile.getPos());
                            System.out.println("Tile has icon: " + (tile.getIcon() != null));
                            if (!tile.getEmpty()) { System.out.println("Tile is not empty. "); }
                            
                            if (tile.getTile() instanceof RotationTile) {
                                panel.rotateTile(tile, cell);
                                System.out.println("Rotation appliquée !");
                            }
                            
                            Node node = panel.getLevel().getGraph().getNodeByCoords(x, y);
                            if (node != null) {
                                Segment segment = node.getCurrentSegment();
                                if (segment != null) {
                                    panel.getLevel().execTest();
                                    panel.refresh();
                                } else {
                                    System.out.println("Aucun segment trouvé, execTest annulé.");
                                }
                            } else {
                                System.out.println("Aucun nœud trouvé, execTest annulé.");
                            }
                        } else {
                            System.out.println("No tile present at this position.");
                        }
                    }
                });
            }
        }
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

	// @Override
	// public void mouseClicked(MouseEvent e) {
	// 	// Taille de la carte en colonnes et lignes
	// 	int cols = panel.getLevel().getSize();
	// 	int rows = panel.getLevel().getSize();
	
	// 	// Calcul de la taille des tuiles
	// 	int tileSize = panel.getCellSize();
	
	// 	// Coordonnées ajustées
	// 	int x = e.getX();
    // 	int y = e.getY();
	
	// 	// Vérification des limites
	// 	if (x < 0 || y < 0 || x >= panel.getWidth() || y >= panel.getHeight()) {
	// 		System.out.println("Clic hors zone");
	// 		return; // Clic en dehors de la zone de jeu
	// 	}
	
	// 	// Conversion en indices de tuiles
	// 	int tileX = x / tileSize;
	// 	int tileY = y / tileSize;

	// 	System.out.println("Vérification des tuiles stockées :");
	// 	for (int i = 0; i < cols; i++) {
	// 	    for (int j = 0; j < rows; j++) {
	// 	        TileModel t = panel.getTiles()[i][j];
	// 	        if (t != null && t.getTile() != null) {
	// 	            System.out.println("Tile trouvée: [" + i + "," + j + "] Type: " + t.getTile().getType());
	// 	        } else {
	// 	            System.out.println("Pas de tuile à [" + i + "," + j + "]");
	// 	        }
	// 	    }
	// 	}
		
	// 	//Logs
	// 	// System.out.println("Grid size: cols=" + cols + ", rows=" + rows);
	// 	// System.out.println("Tile size: " + tileSize);
	// 	// System.out.println("Raw Click Coordinates: x=" + x + ", y=" + y);
	// 	// System.out.println("Panel size: width=" + panel.getWidth() + ", height=" + panel.getHeight());
	// 	// System.out.println("Computed Tile Index: x=" + tileX + ", y=" + tileY);

	// 	// Logique du jeu

    // 	// Vérification que tileX et tileY sont bien dans les limites du tableau
	// 	if (tileX < 0 || tileY < 0 || tileX >= cols || tileY >= rows) {
	// 	    System.out.println("Indices hors limites: tileX=" + tileX + ", tileY=" + tileY);
	// 	    return;
	// 	}

	// 	TileModel tileModel = null;

	// 	// Recherche de la tuile correspondant aux coordonnées cliquées
	// 	for (int i = 0; i < panel.getTiles().length; i++) {
	// 	    for (int j = 0; j < panel.getTiles()[i].length; j++) {
	// 	        TileModel t = panel.getTiles()[i][j];
			
	// 	        if (t != null && t.getTile() != null) {
	// 	            Point p = t.getPoint(); // Récupère les coordonnées enregistrées dans le TileModel
	// 	            if (p.x == tileX && p.y == tileY) { // Vérifie si elles correspondent au clic
	// 	                tileModel = t;
	// 	                break;
	// 	            }
	// 	        }
	// 	    }
	// 	}
		
	// 	// Vérification et exécution des actions sur la tuile trouvée
	// 	if (tileModel != null) {
	// 	    Tile tile = tileModel.getTile();
	// 	    System.out.println("Tuile cliquée: " + tileModel.getPos());
	// 	    System.out.println("Type de tuile: " + tile.getType());
		
	// 	    if (tile instanceof RotationTile) {
	// 	        panel.rotateTile(tileModel);
	// 	        System.out.println("Rotation appliquée !");
	// 	    }
		
	// 	    panel.getLevel().execTest();
	// 	    panel.refresh();
	// 	} else {
	// 	    System.out.println("Aucune tuile valide à cette position !");
	// 	}


	// }

	// @Override
	// public void mousePressed(MouseEvent e) {}

	// @Override
	// public void mouseReleased(MouseEvent e) {}

	// @Override
	// public void mouseEntered(MouseEvent e) {}

	// @Override
	// public void mouseExited(MouseEvent e) {}

	// @Override
	// public void keyTyped(KeyEvent e) {}

	// @Override
	// public void keyPressed(KeyEvent e) {}

	// @Override
	// public void keyReleased(KeyEvent e) {}
}
