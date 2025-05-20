package com.view.components;

import com.util.Verbose;
import com.util.HitboxDebug;
import com.util.Observable;
import com.util.Observer;
import com.core.Level;
import com.core.graph.QuadLineGarageNode;
import com.core.graph.QuadLineNode;
import com.core.segments.Segment;
import com.core.segments.SegmentType;
import com.core.tiles.Tile;
import com.core.tiles.TriangleTile;

import javax.imageio.ImageIO;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.util.ArrayList;
import java.util.List;

/**
 * <h1>LevelViewComponent</h1>
 * <p>
 * The <b>LevelViewComponent</b> class is a custom Swing component responsible
 * for rendering
 * the game grid, tiles, segments, and handling user interactions (such as
 * clicks) on the grid.
 * It observes the game model and notifies observers when user actions occur.
 * </p>
 *
 * <h2>Features:</h2>
 * <ul>
 * <li>Dynamically centers the grid within the component, regardless of window
 * size.</li>
 * <li>Handles tile and segment rendering, including hints and animations.</li>
 * <li>Notifies observers on user interactions (e.g., tile clicks).</li>
 * <li>Supports animated transitions for visual feedback.</li>
 * </ul>
 *
 * <h2>Usage:</h2>
 * <p>
 * Instantiate with a {@link Level} and add to your main game view. Register
 * observers to react to user actions.
 * </p>
 *
 * @author Ouahid HOUAT
 * @author Marc YOUNAN
 * @version 1.2
 */
public class LevelViewComponent extends JPanel implements Observable, Verbose, HitboxDebug {
	private Level level;

	private BufferedImage backgroundImage;

	private Timer animationTimer;
	private int currentOpacity = 0;
	private boolean isAnimating = false;

	private final List<Observer> observers = new ArrayList<>();

	private static int GRID_VERTICAL_OFFSET;

	/**
	 * Constructs a LevelViewComponent for the given level.
	 *
	 * @param level The {@link Level} to display.
	 */
	public LevelViewComponent(Level level) {
		this.level = level;
		int size = level.getSize();

		this.setLayout(new GridLayout(size, size));

		((GridLayout) getLayout()).setHgap(10);
		((GridLayout) getLayout()).setVgap(10);

		this.setPreferredSize(new Dimension(size * 100 * 2, size * 100 * 2));

		try {
			backgroundImage = ImageIO.read(new File("assets/image/LevelImage.png"));
		} catch (Exception e) {
			System.err.println("Warning: Could not load background image.");
		}

		this.clickListeners();
		this.animate();
	}

	/**
	 * Constructs a placeholder LevelViewComponent (no level loaded).
	 */
	public LevelViewComponent() {
		this.setLayout(new BorderLayout());
		JLabel placeholder = new JLabel("No level loaded", JLabel.CENTER);
		this.add(placeholder, BorderLayout.CENTER);
	}

	/**
	 * Sets the current level to display and repaints the component.
	 *
	 * @param level The {@link Level} to display.
	 */
	public void setLevel(Level level) {
		this.level = level;
		repaint();
	}

	/**
	 * Returns the cell size used for rendering.
	 *
	 * @return The cell size in pixels.
	 */
	public int getCellSize() {
		return computeTileSize();
	}

	/**
	 * Dynamically computes the tile size based on the current window width.
	 * Also sets the vertical offset for centering the grid.
	 *
	 * @return The computed tile size in pixels.
	 */
	private int computeTileSize() {
		int w = getWidth();
		if (w < 900) {
			GRID_VERTICAL_OFFSET = 100;
			return 40;
		}
		if (w < 1300) {
			GRID_VERTICAL_OFFSET = 120;
			return 50;
		}
		if (w < 1900) {
			GRID_VERTICAL_OFFSET = 150;
			return 55;
		}
		// GRID_VERTICAL_OFFSET = 140;
		return 70;
	}

	/**
	 * Paints the component, including the background, grid, tiles, segments, and
	 * hints.
	 *
	 * @param g The {@link Graphics} context.
	 */
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (backgroundImage != null) {
			g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
		}
		final Graphics2D g2d = (Graphics2D) g;

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		final int size = this.level.getSize();
		int tileSize = computeTileSize();

		final int gridWidth = size * tileSize + (size + 1);
		final int gridHeight = size * tileSize + (size + 1);

		final int horizontalLevelGap = (getWidth() - gridWidth) / 2;
		final int verticalLevelGap = (getHeight() - gridHeight) / 2 + GRID_VERTICAL_OFFSET;

		ArrayList<QuadLineNode> visitedNodes = new ArrayList<QuadLineNode>();
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				final Tile tile = this.level.getTile(j, i);

				final int coordX = horizontalLevelGap + i * tileSize;
				final int coordY = verticalLevelGap + j * tileSize;

				if (tile == null)
					continue;

				final int[] hintTile = this.level.getHintTile();

				if (hintTile != null) {
					if (i == hintTile[0] && j == hintTile[1]) {
						g2d.setColor(Color.RED);
					} else {
						g2d.setColor(Color.BLACK);
					}
				} else {
					g2d.setColor(Color.BLACK);
				}

				TileComponent.paintComponent(g2d, coordX, coordY, tileSize, tile);
			}
		}

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				final Tile tile = this.level.getTile(j, i);

				if (tile == null)
					continue;

				final int coordX = horizontalLevelGap + j * tileSize;
				final int coordY = verticalLevelGap + i * tileSize;

				QuadLineNode[] edges = tile.getEdges();

				for (int k = 0; k < edges.length; k++) {
					if (visitedNodes.contains(edges[k]))
						continue;
					visitedNodes.add(edges[k]);

					if (HitboxDebug.HITBOX_DEBUG_MODE) {
						if (edges[k] instanceof QuadLineNode) {
							if (tile instanceof TriangleTile) {
								TriangleTile triangle = (TriangleTile) tile;
								NodeComponent.paintTriangleNodeComponent(
										g2d,
										k,
										coordX,
										coordY,
										tileSize,
										triangle.getOrientation());

							} else {
								NodeComponent.paintComponent(
										g2d,
										k,
										horizontalLevelGap,
										verticalLevelGap,
										edges[k],
										tileSize);
							}
						}
					}

					if (edges[k] instanceof QuadLineGarageNode) {
						QuadLineGarageNode edge = (QuadLineGarageNode) edges[k];
						if (tile instanceof TriangleTile) {
							TriangleTile triangle = (TriangleTile) tile;
							GarageComponent.paintTriangleGarageComponent(
									g2d, k,
									coordX, coordY,
									tileSize,
									triangle.getOrientation(),
									((QuadLineGarageNode) edges[k]).getSegmentTypeAccepted());
						} else if (edge.getIsLocked()) {
							g2d.setColor(Color.MAGENTA);
							GarageComponent.paintComponent(
									g2d,
									k,
									horizontalLevelGap,
									verticalLevelGap,
									edges[k],
									tileSize,
									((QuadLineGarageNode) edges[k]).getSegmentTypeAccepted());
						} else {
							g2d.setColor(new Color(0, 0, 0, currentOpacity));
							GarageComponent.paintComponent(
									g2d,
									k,
									horizontalLevelGap,
									verticalLevelGap,
									edges[k],
									tileSize,
									((QuadLineGarageNode) edges[k]).getSegmentTypeAccepted());
						}
					}

					if (edges[k].getCurrentContent() instanceof Segment) {
						if (edges[k].getCurrentContent() == null)
							continue;
						Segment segment = (Segment) edges[k].getCurrentContent();
						if (tile instanceof TriangleTile) {
							TriangleTile triangle = (TriangleTile) tile;
							g2d.setColor(new Color(0, 0, 0, currentOpacity));
							SegmentComponent.paintTriangleSegmentComponent(
									g2d, k,
									coordX, coordY,
									tileSize,
									triangle.getOrientation(),
									segment);
						} else if (segment.getType() == SegmentType.KEY) {
							g2d.setColor(Color.BLUE);
							SegmentComponent.paintComponent(
									g2d,
									k,
									horizontalLevelGap,
									verticalLevelGap,
									edges[k],
									tileSize,
									edges[k].getCurrentContent());
						} else {
							g2d.setColor(new Color(0, 0, 0, currentOpacity));
							SegmentComponent.paintComponent(
									g2d,
									k,
									horizontalLevelGap,
									verticalLevelGap,
									edges[k],
									tileSize,
									edges[k].getCurrentContent());
						}
					}
				}
			}
		}
	}

	/**
	 * Starts the animation for opacity transitions.
	 */
	public void animate() {
		if (isAnimating)
			return;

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

	/**
	 * Adds mouse click listeners to handle user interactions on the grid.
	 * Notifies observers with the clicked cell coordinates.
	 */
	private void clickListeners() {
		final int size = this.level.getSize();

		this.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (isAnimating)
					return;

				final int tileSize = computeTileSize();

				final int gridWidth = size * tileSize + (size + 1);
				final int gridHeight = size * tileSize + (size + 1);

				final int horizontalLevelGap = (getWidth() - gridWidth) / 2;
				final int verticalLevelGap = (getHeight() - gridHeight) / 2 + GRID_VERTICAL_OFFSET;

				Point clickCoords = e.getPoint();

				final int x = (int) (clickCoords.getX() - horizontalLevelGap) / tileSize;
				final int y = (int) (clickCoords.getY() - verticalLevelGap) / tileSize;

				LevelViewComponent.this.notifyObservers(LevelViewComponent.this, new Point(x, y), "EXECUTE");

				LevelViewComponent.this.revalidate();
				LevelViewComponent.this.repaint();
				LevelViewComponent.this.animate();
			}
		});
	}

	/**
	 * Returns the list of observers registered to this component.
	 *
	 * @return The list of observers.
	 */
	@Override
	public List<Observer> getObservers() {
		return this.observers;
	}
}