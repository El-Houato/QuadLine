package com.view.ui;

import com.util.Verbose;

import com.core.Level;
import com.core.graph.Node;
import com.core.segments.Segment;
import com.core.tiles.Tile;

import javax.swing.*;
import javax.swing.border.LineBorder;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.util.ArrayList;

public class LevelPanel extends JPanel implements Verbose {
	private Level level;
	private TileModel[][] tiles;
	private JPanel[][] cells;

	public LevelPanel(Level level) {
		int size = level.getSize();
		this.tiles = new TileModel[size][size];
		this.cells = new JPanel[size][size];

		this.setLayout(new GridLayout(size, size));

		((GridLayout) getLayout()).setHgap(10); 
        ((GridLayout) getLayout()).setVgap(10);

		this.setPreferredSize(new Dimension(size * 100 * 2, size * 100 * 2));

		this.clickListeners();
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
		return 100;
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		final Graphics2D g2d = (Graphics2D) g;

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		final int size = this.level.getSize();

		final int WINDOW_WIDTH = (int) (1920 * 0.6);
        final int WINDOW_HEIGHT = (int) (1080 * 0.6);

        final int segHeight = 5;
        final int tileSize = 75;

		final int horizontalLevelGap = (WINDOW_WIDTH - size * tileSize - (size + 1) * segHeight)/2;
		final int verticalLevelGap = (WINDOW_HEIGHT - size * tileSize - (size + 1) * segHeight)/2;

		ArrayList<Node> visitedNodes = new ArrayList<Node>();

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				final Tile tile = this.level.getTile(j, i);

				final int coordX = horizontalLevelGap + i * (tileSize + segHeight);
				final int coordY = verticalLevelGap + j * (tileSize + segHeight);

				g2d.setColor(new Color(217, 217, 217));
				if (tile == null) g2d.setColor(new Color(230, 230, 230));

        		g2d.fillRect(
        			coordX,
        			coordY,
        			tileSize,
        			tileSize
        		);

        		// Get tile type to display correct icon
        		if (tile == null) continue;

        		ImageIcon tileIcon = resizeImageIcon(tile.getIcon(), tileSize, tileSize);
        		g2d.drawImage(
        			tileIcon.getImage(),
        			coordX + tileIcon.getIconWidth() + 5, coordY + tileIcon.getIconHeight() + 5,
        			tileIcon.getIconWidth(), tileIcon.getIconHeight(),
        			tileIcon.getImageObserver()
        		);

        		// Calculate segment coords
        		Node[] edges = tile.getEdges();

        		for (int k = 0; k < edges.length; k++) {
        			if (visitedNodes.contains(edges[k])) continue;
        			visitedNodes.add(edges[k]);

        			System.out.println(edges[k].getCurrentSegment());
        			if (edges[k].getCurrentSegment() != null) {
        				int segXCoords = 0;
        				int segYCoords = 0;
        				int width = 0;
        				int height = 0;

	        			final int x = horizontalLevelGap + ((edges[k].getJPos() + 1)/2) * (tileSize + segHeight);
	        			final int y = verticalLevelGap + ((edges[k].getIPos() + 1)/2) * (tileSize + segHeight);

        				switch (k) {
        					case 0: {
        						segXCoords = x;
        						segYCoords = y;
        						width = tileSize;
        						height = segHeight;
        						break;
        					}
        					case 1: {
        						segXCoords = x;
        						segYCoords = y;
        						width = segHeight;
        						height = tileSize;
        						break;
        					}
        					case 2: {
        						segXCoords = x;
        						segYCoords = y - segHeight;
        						width = tileSize;
        						height = segHeight;
        						break;
        					}
        					case 3: {
        						segXCoords = x - segHeight;
        						segYCoords = y;
        						width = segHeight;
        						height = tileSize;
        						break;
        					}
        				}

        				this.paintSegment(g, segXCoords, segYCoords, width, height);
        			}
        		}
			}
		}

		System.out.println("ALL DISPLAYED");
	}

	private void paintSegment(Graphics g, int x, int y, int width, int height) {
		final Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.RED);
        g2d.fillRect(
			x,
			y,
			width,
			height
		);
	}

	private void clickListeners() {
		final int size = this.level.getSize();

		final int WINDOW_WIDTH = (int) (1920 * 0.6);
        final int WINDOW_HEIGHT = (int) (1080 * 0.6);

        final int segHeight = 5;
        final int tileSize = 75;

		final int horizontalLevelGap = (WINDOW_WIDTH - size * tileSize - (size + 1) * segHeight)/2;
		final int verticalLevelGap = (WINDOW_HEIGHT - size * tileSize - (size + 1) * segHeight)/2;

		this.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Point clickCoords = e.getPoint();

				final int x = (int) (clickCoords.getX() - horizontalLevelGap - segHeight)/(tileSize + segHeight);
				final int y = (int) (clickCoords.getY() - verticalLevelGap - segHeight)/(tileSize + segHeight);

				System.out.println(new Point(x, y));
				LevelPanel.this.level.execute(y, x, level.getUndoRedoUI());

				LevelPanel.this.revalidate();
				LevelPanel.this.repaint();
			}
		});
	}

	/*
	public void refresh() {
		for (int i = 0; i < tiles.length; i++) {
			for (int j = 0; j < tiles[i].length; j++) {
				Tile tile = level.getTile(i, j);
				Node node = level.getGraph().getNodeByCoords(i * 2, j * 2);
	
				if (node == null) {
					this.log("{ERROR} No Node at (" + (i * 2) + ", " + (j * 2) + ")");
					continue;
				}
	
				Segment segment = node.getCurrentSegment();
				if (segment == null) {
					this.log("{INFO} No Segment at Node (" + (i * 2) + ", " + (j * 2) + ")");
				} else {
					this.log("{OK} Segment found at Node (" + (i * 2) + ", " + (j * 2) + "): " + getSegmentSymbol(segment));
				}
	
				if (tile != null && segment != null) {
					tiles[i][j].setText(getSegmentSymbol(segment));
				} else {
					tiles[i][j].setText("");
				}
			}
		}
		this.revalidate();
    	this.repaint();
	}
	

	private String getSegmentSymbol(Segment segment) {
		switch (segment.getType()) {
			case ONE: return "●";
			case TWO: return "◆";
			case THREE: return "■";
			default: return "○";
		}
	}
	*/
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
    /*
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
	*/	
}
