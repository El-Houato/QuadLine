package com.view.ui;

import com.core.Level;
import com.core.graph.Node;
import com.core.tiles.Tile;
import com.view.SegmentView;
import com.view.SegmentView.SegmentPosition;

import javax.swing.*;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

public class LevelPanel extends JPanel {
	private Level level;
	private TileModel[][] tiles;
	private JPanel[][] cells;
	private int cellSize = 100;

	public LevelPanel(Level level) {
		this.level = level;
		int size = level.getSize();
		this.tiles = new TileModel[size][size];
		this.cells = new JPanel[size][size];

		this.setLayout(new GridLayout(size, size,10,10));
		this.setPreferredSize(new Dimension(size * cellSize, size * cellSize));

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				Tile tile = level.getTile(i, j);
				TileModel t = new TileModel();
				JPanel cell = new JPanel();
				cell.setBackground(new Color(217, 217, 217));
				
				if (tile != null) {
					t.setIcon(resizeImageIcon(tile.getIcon(), cellSize, cellSize));
					t.setPos("Pos: ( "+ i * 2 + ", "+ j * 2 + " )");
					t.setTile(tile);
					t.notEmpty();
					t.setPoint(new Point(i * 2, j * 2));
					System.out.println("Tile Type : " + tile.getType());

					JLabel tileLabel = new JLabel();
					tileLabel.setIcon(t.getIcon());
					tileLabel.setHorizontalAlignment(SwingConstants.CENTER);
					tileLabel.setVerticalAlignment(SwingConstants.CENTER);
					tileLabel.setPreferredSize(new Dimension(cellSize, cellSize));

            		GridBagConstraints gbc = new GridBagConstraints();
            		gbc.gridx = 0;
            		gbc.gridy = 0;
            		gbc.fill = GridBagConstraints.NONE; 
            		gbc.anchor = GridBagConstraints.CENTER; 

            		cell.add(tileLabel, gbc);
				} 

				tiles[i][j] = t;
				cells[i][j] = cell;
				this.add(cell);
			}
		}
		
	}

	//Getters:
	public JPanel[][] getCells() {
		return this.cells;
	}
	public TileModel[][] getTiles() {
		return this.tiles;
	}
	public Level getLevel() {
		return this.level;
	}
	public int getCellSize() {
		return this.cellSize;
	}

	public void refresh() {
		System.out.println("Refreshing Level Panel view...");
		for (Node node : level.getGraph().getNodes()) {
			if (node.getCurrentSegment() == null) continue;

			int x = node.getCoords()[0];
			int y = node.getCoords()[1];

			System.out.println("[OK] Segment found at Node(" + x + ", "+y+")");
	
			int tileX = x / 2; 
			int tileY = y / 2;
			
			if (tileX >= 0 && tileX < tiles.length && tileY >= 0 && tileY < tiles[0].length) {
				JPanel cell = cells[tileX][tileY];

				Component toRemove = null;
				for (Component comp : cell.getComponents()) {
					if (comp instanceof SegmentView) {
						toRemove = comp;
						break;
					}
				}
				if (toRemove != null) {
					cell.remove(toRemove);
				}

				System.out.println("Adding SegmentView to (" + tileX + ", " + tileY + ")");
				SegmentPosition position = getSegmentPosition(x, y);
				if (position != null) {
					System.out.println("[DEBUG] : Checking position at " + position);
					SegmentView segmentView = new SegmentView(node.getCurrentSegment(), position, cellSize);
				
					cell.setLayout(new GridBagLayout());
					GridBagConstraints gbc = new GridBagConstraints();
					gbc.fill = GridBagConstraints.NONE;
			
					switch (position) {
						case DOWN:
							gbc.gridx = 0;
							gbc.gridy = 1;
							gbc.anchor = GridBagConstraints.SOUTH;
							break;
						case UP:
							gbc.gridx = 0;
							gbc.gridy = 0;
							gbc.anchor = GridBagConstraints.NORTH;
							break;
						case LEFT:
							gbc.gridx = 0;
							gbc.gridy = 0;
							gbc.anchor = GridBagConstraints.WEST;
							break;
						case RIGHT:
							gbc.gridx = 1;
							gbc.gridy = 0;
							gbc.anchor = GridBagConstraints.EAST;
							break;
					}

					cell.add(segmentView, gbc);
					segmentView.repaint();
					cell.revalidate();
					cell.repaint();
				}		
			}
		}
		this.revalidate();
		this.repaint();
	}

	public static SegmentPosition getSegmentPosition(int x, int y) {
		int offsetX = x % 2;
		int offsetY = y % 2;
	
		if (offsetX == 0 && offsetY == 1) {
			return SegmentPosition.DOWN;
		} else if (offsetX == 1 && offsetY == 1) {
			return SegmentPosition.LEFT;
		} else if (offsetX == 1 && offsetY == 0) {
			return SegmentPosition.RIGHT;
		} else if (offsetX == 0 && offsetY == 0) {
			return SegmentPosition.UP;
		} else {
			System.out.println("ERREUR : Position non reconnue pour (" + x + "," + y + ")");
			return null; 
		}
	}

	public static ImageIcon resizeImageIcon(ImageIcon icon, int cellWidth, int cellHeight) {
        if (icon == null) return null;

    	int imgWidth = icon.getIconWidth();
    	int imgHeight = icon.getIconHeight();
		
    	int maxWidth = (int) (cellWidth * 0.3);
    	int maxHeight = (int) (cellHeight * 0.3);

    	double widthRatio = (double) maxWidth / imgWidth;
    	double heightRatio = (double) maxHeight / imgHeight;
    	double scaleFactor = Math.min(widthRatio, heightRatio); 

    	int newWidth = (int) (imgWidth * scaleFactor);
    	int newHeight = (int) (imgHeight * scaleFactor);

    	if (newWidth <= 0 || newHeight <= 0) {
    	    return icon; 
    	}

    	Image image = icon.getImage();
    	Image resizedImage = image.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
    	return new ImageIcon(resizedImage);
    }

	public void rotateTile(TileModel rotationTile, JPanel cell) {
		Icon icon = rotationTile.getIcon();
		if (icon instanceof ImageIcon) {
			ImageIcon rotatedIcon = rotateImageIcon((ImageIcon) icon);
        	rotationTile.setIcon(rotatedIcon);
			
        	Component[] components = cell.getComponents();
        	for (Component component : components) {
        	    if (component instanceof JLabel) {
        	        ((JLabel) component).setIcon(rotatedIcon);
        	        break;
        	    }
        	}

        	cell.revalidate();
        	cell.repaint();
		}
	}
	
	private ImageIcon rotateImageIcon(ImageIcon icon) {
		int w = icon.getIconWidth();
		int h = icon.getIconHeight();
	
		BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2d = img.createGraphics();
		g2d.drawImage(icon.getImage(), 0, 0, null);
		g2d.dispose();
	
		BufferedImage rotatedImg = new BufferedImage(h, w, BufferedImage.TYPE_INT_ARGB);
		AffineTransform transform = new AffineTransform();
		transform.translate(h / 2.0, w / 2.0);
		transform.rotate(Math.toRadians(90));
		transform.translate(-w / 2.0, -h / 2.0);
	
		AffineTransformOp op = new AffineTransformOp(transform, AffineTransformOp.TYPE_BILINEAR);
		op.filter(img, rotatedImg);
	
		return new ImageIcon(rotatedImg);
	}
	
}
