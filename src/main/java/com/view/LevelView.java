package com.view;

import com.util.Verbose;
import com.util.HitboxDebug;

import com.core.Level;
import com.core.graph.QuadLineGarageNode;
import com.core.graph.QuadLineNode;

import com.core.tiles.Tile;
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

import javax.swing.Timer;

public class LevelView extends JPanel implements Verbose, HitboxDebug {
	private Level level;

	private Timer animationTimer;
	private int currentOpacity = 0;
	private boolean isAnimating = false;
	private ArrayList<QuadLineNode> oldNodes = new ArrayList<QuadLineNode>();
	private ArrayList<QuadLineNode> newNodes = new ArrayList<QuadLineNode>();

	public LevelView(Level level) {
		this.level = level;
		int size = level.getSize();

		this.setLayout(new GridLayout(size, size));

		((GridLayout) getLayout()).setHgap(10);
		((GridLayout) getLayout()).setVgap(10);

		this.setPreferredSize(new Dimension(size * 100 * 2, size * 100 * 2));

		this.setBackground(Color.WHITE);

		this.clickListeners();

		this.animate();
	}

	// Getters
	public Level getLevel() {
		return this.level;
	}

	public int getCellSize() {
		return 100;
	}

	// private void paintSegment(
	// 	Graphics2D g2d, 
	// 	int k, 
	// 	int horizontalLevelGap, 
	// 	int verticalLevelGap,
	// 	QuadLineNode edge,
	// 	int tileSize,
	// 	Segment segment
	// ) {
	// 	g2d.setColor(new Color(0, 0, 0, currentOpacity));

	// 	g2d.setColor(new Color(0, 0, 0, currentOpacity));
	// 	SegmentComponent.paintComponent(
	// 		g2d,
	// 		k,
	// 		horizontalLevelGap,
	// 		verticalLevelGap,
	// 		edges[k],
	// 		tileSize,
	// 		edges[k].getCurrentContent()
	// 	);
	// }

	@Override
	protected void paintComponent(Graphics g) {
		// System.out.println("\n\n" + this.animationTimer + "\n\n");

		System.out.println("paintComponent called");

		super.paintComponent(g);
		final Graphics2D g2d = (Graphics2D) g;

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		final int size = this.level.getSize();

		final int WINDOW_WIDTH = (int) (1920 * 0.6);
		final int WINDOW_HEIGHT = (int) (1080 * 0.6);

		final int tileSize = 75;

		final int horizontalLevelGap = (WINDOW_WIDTH - size * tileSize - (size + 1)) / 2;
		final int verticalLevelGap = (WINDOW_HEIGHT - size * tileSize - (size + 1)) / 2;

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				final Tile tile = this.level.getTile(j, i);

				final int coordX = horizontalLevelGap + i * tileSize;
				final int coordY = verticalLevelGap + j * tileSize;

				if (tile == null) continue;

				TileComponent.paintComponent(g2d, coordX, coordY, tileSize, tile);
			}
		}

		ArrayList<QuadLineNode> visitedNodes = new ArrayList<QuadLineNode>();

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				final Tile tile = this.level.getTile(j, i);

				if (tile == null) continue;

				// Calculate segment coords
				QuadLineNode[] edges = tile.getEdges();

				for (int k = 0; k < edges.length; k++) {
					if (visitedNodes.contains(edges[k])) continue;
					visitedNodes.add(edges[k]);

					if (HitboxDebug.HITBOX_DEBUG_MODE) {
						if(edges[k] instanceof QuadLineNode) {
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

					if (edges[k] instanceof QuadLineGarageNode){
						QuadLineGarageNode edge = (QuadLineGarageNode) edges[k];

						if(edge.getIsLocked()){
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
						} else {
							g2d.setColor(new Color(0, 0, 0, currentOpacity));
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

						if(segment.getType() == SegmentType.KEY) {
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
						} else {
							g2d.setColor(new Color(0, 0, 0, currentOpacity));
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

	public void animate() {
		if (isAnimating) return;

		isAnimating = true;
		currentOpacity = 0;

		animationTimer = new Timer(5, e -> {
			currentOpacity += 50;

			if (currentOpacity >= 255) {
				((Timer) e.getSource()).stop();
				currentOpacity = 255;
				isAnimating = false;
			}

			repaint();
		});
		animationTimer.start();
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
				if (isAnimating) return;

				Point clickCoords = e.getPoint();

				final int x = (int) (clickCoords.getX() - horizontalLevelGap) / tileSize;
				final int y = (int) (clickCoords.getY() - verticalLevelGap) / tileSize;

				LevelView.this.level.execute(y, x);

				LevelView.this.revalidate();
				LevelView.this.repaint();
				LevelView.this.animate();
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
	
	public void reloadLevel() { 
		new LevelView(this.level); 
		//TODO : rajouter la fonction de fermeture de l'ecran
	}

}
