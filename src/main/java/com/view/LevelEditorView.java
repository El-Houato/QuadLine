package com.view;

import com.model.LevelEditorModel;

// Own packages utils
import com.util.Observer;
import com.util.Observable;
import com.util.HitboxDebug;

// Own packages core
import com.core.tiles.*;
import com.core.graph.*;

// Own packages components
import com.view.components.*;

// GUI Utils
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
// Java utils
import java.util.ArrayList;
import java.util.List;

/**
 * <h1>LevelEditorView</h1>
 * <p>
 * The <b>LevelEditorView</b> class represents the graphical view for the level
 * editor.
 * It allows users to create, modify, and save custom levels through an
 * interactive GUI.
 * </p>
 * <h2>Main Features:</h2>
 * <ul>
 * <li>Displays the level grid and placed tiles</li>
 * <li>Inventory of tiles to place (rotation, translation, etc.)</li>
 * <li>Handles clicks for placing, deleting, or modifying tiles</li>
 * <li>Context menu for advanced tile actions</li>
 * <li>Save button for the current level</li>
 * <li>Implements <code>Observer</code> and <code>Observable</code> for
 * communication with the model and controller</li>
 * </ul>
 *
 * <h2>Usage Example:</h2>
 * 
 * <pre>
 * LevelEditorModel model = new LevelEditorModel();
 * LevelEditorView editorView = new LevelEditorView(model);
 * JFrame frame = new JFrame();
 * frame.add(editorView);
 * frame.setVisible(true);
 * </pre>
 *
 * @author Maxence ABRILE
 * @author Mohamed IBRIR
 * @version 1.0
 */
public class LevelEditorView extends JPanel implements Observer, Observable, HitboxDebug {
	private final List<Observer> observers = new ArrayList<>();

	private LevelEditorModel model;

	private JPanel levelSection;
	private JPanel levelComponent;
	private JPanel inventorySection;

	private final int tileSize = 74;

	/**
	 * Constructs the level editor view and initializes its graphical components.
	 *
	 * @param model The level editor model to observe and manipulate.
	 */
	public LevelEditorView(LevelEditorModel model) {
		this.model = model;
		this.model.addObserver(this);

		this.setLayout(new BorderLayout());

		this.levelSection = new JPanel();
		this.inventorySection = new JPanel();

		this.initLevelComponent();
		this.initInventory();

		final JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.setPreferredSize(new Dimension(200, 40));

		final JButton saveButton = new JButton("Save");
		saveButton.setBounds(10, 10, 100, 20);
		saveButton.addActionListener(e -> notifyObservers(this, null, "level-saved"));

		buttonPanel.add(saveButton);

		this.add(buttonPanel, BorderLayout.NORTH);
		this.add(this.levelSection, BorderLayout.CENTER);
		this.add(this.inventorySection, BorderLayout.SOUTH);

		// setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

		// JLabel titleLabel = new JLabel("Level Editor");
		// add(titleLabel);

		// JButton homeButton = new JButton("HOME");
		// homeButton.addActionListener(e -> notifyObservers(this,
		// GameState.TITLE_SCREEN, "CHANGE_GAMESTATE"));
		// add(homeButton);

		// JButton saveButton = new JButton("Save Level");
		// saveButton.addActionListener(e -> notifyObservers(this, null, "SAVE_LEVEL"));
		// add(saveButton);

		// JButton loadButton = new JButton("Load Level");
		// loadButton.addActionListener(e -> notifyObservers(this, null, "LOAD_LEVEL"));
		// add(loadButton);
	}

	/**
	 * Initializes the display area for the level grid and handles tile rendering.
	 * Adds a MouseListener to handle clicks on the grid (placement, deletion,
	 * context menu).
	 */
	private void initLevelComponent() {
		final int size = LevelEditorView.this.model.getSize();

		this.levelSection.setLayout(new BorderLayout());
		this.levelSection.setPreferredSize(new Dimension(
				(size + 1) * LevelEditorView.this.tileSize,
				(size + 1) * LevelEditorView.this.tileSize));

		this.levelComponent = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);

				final int gridWidth = LevelEditorView.this.tileSize * size;
				final int gridHeight = LevelEditorView.this.tileSize * size;

				final int offsetX = (getWidth() - gridWidth) / 2;
				final int offsetY = (getHeight() - gridHeight) / 2;

				final Graphics2D g2d = (Graphics2D) g;

				for (int i = 0; i < size; i++) {
					for (int j = 0; j < size; j++) {
						final int coordX = i * LevelEditorView.this.tileSize;
						final int coordY = j * LevelEditorView.this.tileSize;

						// Display empty tiles
						g2d.setColor(new Color(200, 200, 200));
						g2d.setStroke(new BasicStroke(2));

						g2d.drawRect(coordX + offsetX, coordY + 5, LevelEditorView.this.tileSize,
								LevelEditorView.this.tileSize);
					}
				}

				for (int i = 0; i < size; i++) {
					for (int j = 0; j < size; j++) {
						final int coordX = i * LevelEditorView.this.tileSize;
						final int coordY = j * LevelEditorView.this.tileSize;

						// Display empty tiles
						if (LevelEditorView.this.model.getTile(i, j) == null)
							continue;

						g2d.setColor(Color.BLACK);
						TileComponent.paintComponent(g2d, coordX + offsetX, coordY + 5, LevelEditorView.this.tileSize,
								LevelEditorView.this.model.getTile(i, j));
					}
				}

				ArrayList<QuadLineNode> visitedNodes = new ArrayList<QuadLineNode>();

				for (int i = 0; i < size; i++) {
					for (int j = 0; j < size; j++) {
						@SuppressWarnings("unused")
						final int coordX = i * LevelEditorView.this.tileSize;
						@SuppressWarnings("unused")
						final int coordY = j * LevelEditorView.this.tileSize;

						final Tile tile = LevelEditorView.this.model.getTile(i, j);

						// Display empty tiles
						if (tile == null)
							continue;

						QuadLineNode[] edges = tile.getEdges();

						for (int k = 0; k < edges.length; k++) {
							if (visitedNodes.contains(edges[k]))
								continue;
							visitedNodes.add(edges[k]);

							if (edges[k] == null)
								continue;

							if (edges[k] instanceof QuadLineGarageNode) {
								g2d.setColor(new Color(0, 0, 0));
								GarageComponent.paintComponent(
										g2d,
										k,
										offsetX,
										(offsetY - LevelEditorView.this.tileSize / 2 + SegmentComponent.segHeight / 2)
												+ 8,
										edges[k],
										tileSize,
										((QuadLineGarageNode) edges[k]).getSegmentTypeAccepted());
							}

							if (edges[k].getCurrentContent() != null) {
								g2d.setColor(new Color(0, 0, 0));
								SegmentComponent.paintComponent(
										g2d,
										k,
										offsetX,
										(offsetY - LevelEditorView.this.tileSize / 2 + SegmentComponent.segHeight / 2)
												+ 8,
										edges[k],
										LevelEditorView.this.tileSize,
										edges[k].getCurrentContent());
							}
						}
					}
				}
			}
		};

		this.levelComponent.addMouseListener(new MouseAdapter() {
			@SuppressWarnings("unused")
			@Override
			public void mouseClicked(MouseEvent e) {
				final int size = LevelEditorView.this.model.getSize();
				final int tileSize = LevelEditorView.this.tileSize;

				final int gridWidth = tileSize * size;
				final int gridHeight = tileSize * size;

				final int offsetX = (levelComponent.getWidth() - gridWidth) / 2;
				final int offsetY = (levelComponent.getHeight() - gridHeight) / 2;

				final int i = (e.getX() - offsetX) / tileSize;
				final int j = (e.getY() - 5) / tileSize;

				if (i < 0 || j < 0 || i >= size || j >= size)
					return;

				if (SwingUtilities.isLeftMouseButton(e)) {
					notifyObservers(LevelEditorView.this, new int[] { i, j }, "tile-placed");
				}

				if (SwingUtilities.isRightMouseButton(e)) {
					if (LevelEditorView.this.model.getTile(i, j) == null)
						return;

					LevelEditorView.this.displayMenuPanel(e.getPoint(), i, j);
				}
			}
		});

		this.levelSection.add(this.levelComponent, BorderLayout.CENTER);
	}

	/**
	 * Displays a context menu (right-click) on a tile in the grid, offering actions
	 * such as rotation, adding/removing segments, garage management, or tile
	 * deletion.
	 *
	 * @param point The click position in the component.
	 * @param i     The row index of the tile.
	 * @param j     The column index of the tile.
	 */
	private void displayMenuPanel(Point point, int i, int j) {
		JPopupMenu popup = new JPopupMenu();

		// FIRST SECTION
		JMenuItem infoItem = new JMenuItem("Afficher infos");
		infoItem.addActionListener(e -> {
			// System.out.println("Afficher infos de la tuile cliquée");
		});

		popup.add(infoItem);

		popup.addSeparator();

		// SECOND SECTION
		Tile tile = this.model.getTile(i, j);

		if (!(tile instanceof RotationTile)) {
			JMenu rotateSubMenu = new JMenu("Rotate");
			JMenuItem rotRight = new JMenuItem("Clockwise");
			JMenuItem rotLeft = new JMenuItem("Counter clockwise");

			rotRight.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "rotate-tile-right"));
			rotLeft.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "rotate-tile-left"));

			rotateSubMenu.add(rotLeft);
			rotateSubMenu.add(rotRight);

			popup.add(rotateSubMenu);
		}

		JMenu addSegmentSubMenu = new JMenu("ADD/DEL Segment");
		JMenuItem segmentTop = new JMenuItem("UP");
		JMenuItem segmentRight = new JMenuItem("RIGHT");
		JMenuItem segmentBottom = new JMenuItem("DOWN");
		JMenuItem segmentLeft = new JMenuItem("LEFT");

		JMenuItem toggleGarageItem = new JMenu("Toggle Garage");
		JMenuItem GarageTop = new JMenuItem("UP");
		JMenuItem GarageRight = new JMenuItem("RIGHT");
		JMenuItem GarageBottom = new JMenuItem("DOWN");
		JMenuItem GarageLeft = new JMenuItem("LEFT");

		GarageTop.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "toggle-garage-up"));
		GarageRight.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "toggle-garage-right"));
		GarageBottom.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "toggle-garage-bottom"));
		GarageLeft.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "toggle-garage-left"));

		toggleGarageItem.add(GarageTop);
		toggleGarageItem.add(GarageRight);
		toggleGarageItem.add(GarageBottom);
		toggleGarageItem.add(GarageLeft);

		popup.add(toggleGarageItem);

		segmentTop.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "toggle-segment-up"));
		segmentRight.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "toggle-segment-right"));
		segmentBottom.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "toggle-segment-bottom"));
		segmentLeft.addActionListener(e -> notifyObservers(this, new int[] { i, j }, "toggle-segment-left"));

		addSegmentSubMenu.add(segmentTop);
		addSegmentSubMenu.add(segmentRight);
		addSegmentSubMenu.add(segmentBottom);
		addSegmentSubMenu.add(segmentLeft);

		popup.add(addSegmentSubMenu);

		popup.addSeparator();

		// THIRD SECTION
		JMenuItem deleteItem = new JMenuItem("Delete tile");
		deleteItem.addActionListener(e -> {
			notifyObservers(this, new int[] { i, j }, "tile-deleted");
		});

		popup.add(deleteItem);

		popup.show(levelComponent, point.x, point.y);
	}

	/**
	 * Initializes the inventory bar containing the different tiles available for
	 * placement in the grid.
	 * Adds a MouseListener to each tile for selection.
	 */
	private void initInventory() {
		this.inventorySection.setLayout(new FlowLayout());

		final JLabel rotTile1 = new JLabel(
				this.resizeIcon(new RotationTile(0, 0, 4, Tile.DirectionType.DIRECT).getIcon(), 50, 50));
		rotTile1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				model.setCurrentTile(RotationTile.class, Tile.DirectionType.DIRECT);
				notifyObservers(LevelEditorView.this, RotationTile.class, "item-selected");
			}
		});

		final JLabel rotTile2 = new JLabel(
				this.resizeIcon(new RotationTile(0, 0, 4, Tile.DirectionType.INDIRECT).getIcon(), 50, 50));
		rotTile2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				model.setCurrentTile(RotationTile.class, Tile.DirectionType.INDIRECT);
				notifyObservers(LevelEditorView.this, RotationTile.class, "item-selected");
			}
		});

		final JLabel weakTransTile = new JLabel(
				this.resizeIcon(new WeakTranslationTile(0, 0, 4, Tile.Direction.RIGHT).getIcon(), 50, 50));
		weakTransTile.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				notifyObservers(LevelEditorView.this, WeakTranslationTile.class, "item-selected");
			}
		});

		final JLabel strongTransTile = new JLabel(
				this.resizeIcon(new StrongTranslationTile(0, 0, 4, Tile.Direction.RIGHT).getIcon(), 50, 50));
		strongTransTile.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				notifyObservers(LevelEditorView.this, StrongTranslationTile.class, "item-selected");
			}
		});

		this.inventorySection.add(rotTile1);
		this.inventorySection.add(rotTile2);
		this.inventorySection.add(weakTransTile);
		this.inventorySection.add(strongTransTile);
	}

	/**
	 * Resizes an icon to the specified size.
	 *
	 * @param icon   The icon to resize.
	 * @param width  Target width.
	 * @param height Target height.
	 * @return The resized icon.
	 */
	private ImageIcon resizeIcon(ImageIcon icon, int width, int height) {
		Image img = icon.getImage();
		Image resizedImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		return new ImageIcon(resizedImg);
	}

	/**
	 * Updates the view according to notifications from the model.
	 * Refreshes the grid display if a tile has been modified.
	 *
	 * @param o      The observable that emitted the notification.
	 * @param arg    Optional argument (e.g., coordinates or tile type).
	 * @param action Action to perform (e.g., "tile-updated",
	 *               "current-tile-updated").
	 */
	@Override
	public void update(Observable o, Object arg, String action) {
		if (o instanceof LevelEditorModel) {
			if (action.equals("tile-updated")) {
				this.levelComponent.repaint();
			}

			// if (arg instanceof Tile) {
			if (action.equals("current-tile-updated")) {
				System.out.println("current-tile-updated");
			}
			// }
		}
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}