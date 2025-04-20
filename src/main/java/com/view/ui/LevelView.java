package com.view.ui;

import com.util.Verbose;
import com.util.HitboxDebug;

import com.core.Level;
import com.core.graph.QuadLineGarageNode;
import com.core.graph.QuadLineNode;

import com.core.tiles.Tile;
import com.core.tiles.TriangleTile;
import com.view.components.TileComponent;
import com.view.components.SegmentComponent;
import com.view.components.GarageComponent;

// Debug
import com.view.components.NodeComponent;

import com.core.segments.*;

import javax.swing.*;

import java.awt.*;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import java.util.ArrayList;

public class LevelView extends JPanel implements Verbose, HitboxDebug {
	private Level level;

	public LevelView(Level level) {
		this.level = level;
		int size = level.getSize();

		this.setLayout(new GridLayout(size, size));

		((GridLayout) getLayout()).setHgap(10);
		((GridLayout) getLayout()).setVgap(10);

		this.setPreferredSize(new Dimension(size * 100 * 2, size * 100 * 2));

		this.setBackground(Color.WHITE);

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

				if (tile == null) continue;

				final int coordX = horizontalLevelGap + j * tileSize;
				final int coordY = verticalLevelGap + i * tileSize;

				// Calculate segment coords
				QuadLineNode[] edges = tile.getEdges();

				for (int k = 0; k < edges.length; k++) {
					if (visitedNodes.contains(edges[k])) continue;
					visitedNodes.add(edges[k]);

					//if (HitboxDebug.HITBOX_DEBUG_MODE) {
						if(edges[k] instanceof QuadLineNode) {
							if (tile instanceof TriangleTile){
								TriangleTile triangle = (TriangleTile) tile;
								System.out.println("Triangle tile at: " + i + "," + j);
								NodeComponent.paintTriangleNodeComponent(
									g2d,
									k,
									coordX,
									coordY,
									tileSize, 
									triangle.getOrientation()
								);
								System.out.println("Tile (" + i + "," + j + "), orientation=" + triangle.getOrientation());
								System.out.println("Coordonnes (" + coordX + "," + coordY + ")");
								System.out.println("edge[0] = " + edges[0]);
								System.out.println("edge[1] = " + edges[1]);
								System.out.println("edge[2] = " + edges[2]);

							} else {
								NodeComponent.paintComponent(
									g2d,
									k,
									horizontalLevelGap,
									verticalLevelGap,
									edges[k],
									tileSize
								);
							}
						}
					//}

					if (edges[k] instanceof QuadLineGarageNode){
						QuadLineGarageNode edge = (QuadLineGarageNode) edges[k];
						if (tile instanceof TriangleTile triangle) {
							GarageComponent.paintTriangleGarageComponent(
								g2d, k,
								coordX, coordY,
								tileSize,
								triangle.getOrientation(),
								((QuadLineGarageNode) edges[k]).getSegmentTypeAccepted()
							);
						}else if (edge.getIsLocked()){
							g2d.setColor(Color.MAGENTA);
							GarageComponent.paintComponent(
							g2d,
							k,
							horizontalLevelGap,
							verticalLevelGap,
							edges[k],
							tileSize,
							((QuadLineGarageNode) edges[k]).getSegmentTypeAccepted()
							);
						}else{
							g2d.setColor(Color.BLACK);
							GarageComponent.paintComponent(
							g2d,
							k,
							horizontalLevelGap,
							verticalLevelGap,
							edges[k],
							tileSize,
							((QuadLineGarageNode) edges[k]).getSegmentTypeAccepted()
						);
						}
					}
				
					if (edges[k].getCurrentContent() instanceof Segment) {
						if (edges[k].getCurrentContent() == null) continue;
						Segment segment = (Segment) edges[k].getCurrentContent();
						if (tile instanceof TriangleTile triangle) {
							SegmentComponent.paintTriangleSegmentComponent(
								g2d, k,
								coordX, coordY,
								tileSize,
								triangle.getOrientation(),
								segment
							);
						} else if(segment.getType() == SegmentType.KEY) {
							g2d.setColor(Color.BLUE);
							SegmentComponent.paintComponent(
							g2d,
							k,
							horizontalLevelGap,
							verticalLevelGap,
							edges[k],
							tileSize,
							edges[k].getCurrentContent()
						);
						}else{
							g2d.setColor(Color.BLACK);
							SegmentComponent.paintComponent(
							g2d,
							k,
							horizontalLevelGap,
							verticalLevelGap,
							edges[k],
							tileSize,
							edges[k].getCurrentContent()
						);
						}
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

				LevelView.this.level.execute(y, x);

				LevelView.this.revalidate();
				LevelView.this.repaint();
			}
		});
	}

	
	public static ImageIcon resizeImageIcon(ImageIcon icon, int cellWidth, int cellHeight) {
		if (icon == null)
			return null;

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

}
