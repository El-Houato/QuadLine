package com.controller;

import com.view.ui.LevelPanel;
import com.view.ui.TileModel;
import com.core.Level;
import com.core.graph.Node;
import com.core.segments.Segment;
import com.core.tiles.RotationTile;
import com.core.tiles.Tile;
import com.core.tiles.TranslationTile;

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
	}

	private void addClickListeners() {
        JPanel[][] cells = panel.getCells();
        
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                final int x = i * 2; 
                final int y = j * 2; 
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
                                System.out.println("Rotation applied!");
                            }
							else if (tile.getTile() instanceof TranslationTile) {
                                System.out.println("Translation applied!");
                            }

                            Node node = panel.getLevel().getGraph().getNodeByCoords(x, y);
                            if (node != null) {

                                System.out.println("[DEBUG] Vérification des Nodes de la Tile (" + x + ", " + y + ")");

                                for (Node n : tile.getTile().getNodes()) {
                                    System.out.println("[DEBUG] Node (" + n.getCoords()[0] + ", " + n.getCoords()[1] + ")");
                                    if (n.getCurrentSegment() != null) {
                                        panel.getLevel().execTest();
                                        panel.refresh();
                                        System.out.println("[DEBUG] Segment trouvé sur Node (" + n.getCoords()[0] + ", " + n.getCoords()[1] + ")");
                                    } else {
                                        System.out.println("[DEBUG] Aucun segment sur Node (" + n.getCoords()[0] + ", " + n.getCoords()[1] + ")");
                                    }

                                    System.out.println("------------------");
                                }


                                Segment segment = node.getCurrentSegment();
                                if (segment != null) {
                                    //panel.getLevel().execTest();
                                    //panel.refresh();
                                } else {
                                    System.out.println("No segment found " + x + " and " + y +", execTest canceled.");
                                }
                            } else {
                                System.out.println("No nodes found, execTest canceled.");
                            }
                        } else {
                            System.out.println("No tile present at this position.");
                        }
                    }
                });
            }
        }
		panel.refresh();
    }
    

}
