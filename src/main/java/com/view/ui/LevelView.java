package com.view.ui;

import com.util.Verbose;

import com.core.Level;
import com.core.graph.QuadLineGarageNode;
import com.core.graph.QuadLineNode;

import com.core.tiles.Tile;
import com.view.components.TileComponent;
import com.view.components.SegmentComponent;
import com.view.components.GarageComponent;

import com.core.segments.Segment;

import javax.swing.*;

import java.awt.*;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.util.ArrayList;

public class LevelView extends JPanel implements Verbose {
	private Level level;

	public LevelView(Level level) {
		this.level = level;
		int size = level.getSize();

		this.setLayout(new GridLayout(size, size));

		((GridLayout) getLayout()).setHgap(10);
		((GridLayout) getLayout()).setVgap(10);

		this.setPreferredSize(new Dimension(size * 100 * 2, size * 100 * 2));

		this.clickListeners();
	}

	// Getters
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

		final int tileSize = 75;

		final int horizontalLevelGap = (WINDOW_WIDTH - size * tileSize - (size + 1)) / 2;
		final int verticalLevelGap = (WINDOW_HEIGHT - size * tileSize - (size + 1)) / 2;

		ArrayList<QuadLineNode> visitedNodes = new ArrayList<QuadLineNode>();

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				final Tile tile = this.level.getTile(j, i);

				final int coordX = horizontalLevelGap + i * tileSize;
				final int coordY = verticalLevelGap + j * tileSize;

				if (tile == null) continue;

				TileComponent.paintComponent(g2d, coordX, coordY, tileSize, tile);
			}
		}

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				final Tile tile = this.level.getTile(j, i);

				final int coordX = horizontalLevelGap + i * tileSize;
				final int coordY = verticalLevelGap + j * tileSize;

				if (tile == null) continue;

				// Calculate segment coords
				QuadLineNode[] edges = tile.getEdges();

				for (int k = 0; k < edges.length; k++) {
					if (visitedNodes.contains(edges[k])) continue;
					visitedNodes.add(edges[k]);

					// System.out.println("DISPLAYED NODE: " + (edges[k] instanceof QuadLineGarageNode));

					if(edges[k] instanceof QuadLineGarageNode){
						// Change color
						GarageComponent.paintComponent(
							g2d,
							k,
							horizontalLevelGap,
							verticalLevelGap,
							edges[k],
							tileSize,
							edges[k].getCurrentContent().getType()
						);
					}
					
					if (edges[k].getCurrentContent() instanceof Segment) {
						SegmentComponent.paintComponent(
							g2d,
							k,
							horizontalLevelGap,
							verticalLevelGap,
							edges[k],
							tileSize,
							edges[k].getCurrentContent().getType()
						);
					}
				}
			}
		}
	}

	private void clickListeners() {
		final int size = this.level.getSize();

		final int WINDOW_WIDTH = (int) (1920 * 0.6);
		final int WINDOW_HEIGHT = (int) (1080 * 0.6);

		final int tileSize = 75;

		final int horizontalLevelGap = (WINDOW_WIDTH - size * tileSize - (size + 1)) / 2;
		final int verticalLevelGap = (WINDOW_HEIGHT - size * tileSize - (size + 1)) / 2;

		this.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Point clickCoords = e.getPoint();

				final int x = (int) (clickCoords.getX() - horizontalLevelGap) / tileSize;
				final int y = (int) (clickCoords.getY() - verticalLevelGap) / tileSize;

				LevelView.this.level.execute(y, x, LevelView.this.level.getUndoRedoModel());

				LevelView.this.revalidate();
				LevelView.this.repaint();
			}
		});
	}

	/*
	 * public void rotateTile(TileUI rotationTile, JPanel cell) {
	 * Icon icon = rotationTile.getIcon();
	 * if (icon instanceof ImageIcon) {
	 * ImageIcon rotatedIcon = rotateImageIcon((ImageIcon) icon);
	 * rotationTile.setIcon(rotatedIcon);
	 * 
	 * Component[] components = cell.getComponents();
	 * for (Component component : components) {
	 * if (component instanceof JLabel) {
	 * ((JLabel) component).setIcon(rotatedIcon);
	 * break;
	 * }
	 * }
	 * 
	 * cell.revalidate();
	 * cell.repaint();
	 * }
	 * }
	 * 
	 * private ImageIcon rotateImageIcon(ImageIcon icon) {
	 * int w = icon.getIconWidth();
	 * int h = icon.getIconHeight();
	 * 
	 * BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
	 * Graphics2D g2d = img.createGraphics();
	 * g2d.drawImage(icon.getImage(), 0, 0, null);
	 * g2d.dispose();
	 * 
	 * BufferedImage rotatedImg = new BufferedImage(h, w,
	 * BufferedImage.TYPE_INT_ARGB);
	 * AffineTransform transform = new AffineTransform();
	 * transform.translate(h / 2.0, w / 2.0);
	 * transform.rotate(Math.toRadians(90));
	 * transform.translate(-w / 2.0, -h / 2.0);
	 * 
	 * AffineTransformOp op = new AffineTransformOp(transform,
	 * AffineTransformOp.TYPE_BILINEAR);
	 * op.filter(img, rotatedImg);
	 * 
	 * return new ImageIcon(rotatedImg);
	 * }
	 */
}
