package com.controller;

import com.view.ui.LevelPanel;
import com.view.ui.TileModel;
import com.core.graph.Node;
import com.core.tiles.RotationTile;
import com.core.tiles.Tile;
import com.core.tiles.TranslationTile;

import javax.swing.*;

import java.awt.event.MouseEvent;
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
                        
                        if (tile == null || tile.getTile()==null) {
                            System.out.println("No tile present at this position.");
                            return;
                        }
                        Tile currentTile = tile.getTile();
                        System.out.println("Tile position: " + tile.getPos());
                        System.out.println("Tile has icon: " + (tile.getIcon() != null));
                        if (!tile.getEmpty()) { System.out.println("Tile is not empty. "); }
                            
                        boolean segmentFound = false;
                        for (Node node : tile.getTile().getNodes()) {
                            if (node.getCurrentContent() != null) {
                                System.out.println("[DEBUG] Segment found on Node (" + node.getCoords()[0] + ", " + node.getCoords()[1] + ")");
                                segmentFound = true;
                                break;
                            }
                        }

                        if (!segmentFound) {
                            System.out.println("No segment found on this Tile, execTest canceled.");
                            return;
                        }
                        System.out.println("Executing Tile action ...");;
                        currentTile.execute(panel.getLevel().getGraph());
                        if (currentTile instanceof RotationTile) {
                            panel.rotateTile(tile, cell);
                            System.out.println("Rotation applied!");
                        }
						else if (currentTile instanceof TranslationTile) {
                            System.out.println("Translation applied!");
                        }
		                panel.refresh();
                    }
                });
            }
        }
    }
}
