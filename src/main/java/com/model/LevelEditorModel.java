package com.model;

// Own packages utils
import com.util.Observer;
import com.util.Observable;

// Own packages core
import com.core.Level;
import com.core.graph.QuadLineNode;
import com.core.segments.Segment;
import com.core.segments.SegmentType;
import com.core.graph.QuadLineGarageNode;
import com.core.tiles.RotationTile;
import com.core.tiles.Tile;
import com.core.tiles.behaviour.Rotatable;

// Java utils
import java.util.ArrayList;
import java.util.List;

/**
 * <h1>LevelEditorModel</h1>
 * <p>
 * The <b>LevelEditorModel</b> class represents the data and logic for the level
 * editor.
 * It manages the current level grid, the selected tile type, and provides
 * methods to modify the level
 * (add, rotate, or delete tiles, toggle segments and garages, and save the
 * level).
 * </p>
 * <h2>Main Features:</h2>
 * <ul>
 * <li>Stores and manages the current editable level</li>
 * <li>Keeps track of the selected tile type and direction</li>
 * <li>Provides methods to add, rotate, and delete tiles</li>
 * <li>Allows toggling of segments and garages on tile edges</li>
 * <li>Handles saving the level to a JSON file</li>
 * <li>Implements <code>Observable</code> to notify views and controllers of
 * changes</li>
 * </ul>
 *
 * @author Maxence ABRILE
 * @author Mohamed IBRIR
 * @version 1.0
 */
public class LevelEditorModel implements Observable {
	private final List<Observer> observers = new ArrayList<>();

	private Level level;
	private final int size = 5;

	private Class<? extends Tile> currentTile;
	private Tile.DirectionType currentDirectionType = null;

	public LevelEditorModel() {
		this.level = new Level(this.size);
	}

	/**
	 * Returns the size of the level grid.
	 *
	 * @return The grid size (number of rows/columns).
	 */
	public int getSize() {
		return this.size;
	}

	/**
	 * Returns the tile at the specified grid coordinates.
	 *
	 * @param i The row index.
	 * @param j The column index.
	 * @return The Tile at (i, j), or null if empty.
	 */
	public Tile getTile(int i, int j) {
		return this.level.getTile(j, i);
	}

	/**
	 * Places the currently selected tile at the specified grid coordinates.
	 *
	 * @param i The row index.
	 * @param j The column index.
	 */
	public void setTile(int i, int j) {
		if (currentTile == null)
			return;

		try {
			Tile tile;
			if (currentTile == RotationTile.class) {
				tile = new RotationTile(j, i, this.size, this.currentDirectionType);
			} else {
				tile = currentTile.getConstructor(int.class, int.class, int.class).newInstance(j, i, this.size);
			}
			this.level.addTile(
					tile,
					new boolean[][] { { false, false }, { false, false }, { false, false }, { false, false } },
					new int[] { 0, 0, 0, 0 });
			notifyObservers(this, null, "tile-updated");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Sets the currently selected tile type for placement.
	 *
	 * @param tile The tile class to select.
	 */
	public void setCurrentTile(Class<? extends Tile> tile) {
		this.currentTile = tile;
		notifyObservers(this, null, "current-tile-updated");
	}

	/**
	 * Rotates the tile at the specified coordinates to the right (clockwise).
	 *
	 * @param i The row index.
	 * @param j The column index.
	 */
	public void rotateTileRight(int i, int j) {
		if (this.level.getTile(j, i) instanceof Rotatable) {
			((Rotatable) this.level.getTile(j, i)).rotateRight();
			notifyObservers(this, null, "tile-updated");
		}
	}

	/**
	 * Rotates the tile at the specified coordinates to the left (counterclockwise).
	 *
	 * @param i The row index.
	 * @param j The column index.
	 */
	public void rotateTileLeft(int i, int j) {
		if (this.level.getTile(j, i) instanceof Rotatable) {
			((Rotatable) this.level.getTile(j, i)).rotateLeft();
			notifyObservers(this, null, "tile-updated");
		}
	}

	/**
	 * Toggles a segment on the specified edge of the tile at the specified
	 * coordinates.
	 *
	 * @param i      The row index.
	 * @param j      The column index.
	 * @param segPos The edge position (0: up, 1: left, 2: bottom, 3: right).
	 */
	private void toggleSegment(int i, int j, int segPos) {
		final Tile tile = this.level.getTile(j, i);

		// if (tile == null || tile.getEdge(segPos) == null) return; // In case of
		if (tile == null)
			return;

		if (tile.getEdge(segPos).getCurrentContent() != null)
			tile.getEdge(segPos).setContent(null);
		else
			tile.getEdge(segPos).setContent(new Segment(SegmentType.ZERO, false));

		notifyObservers(this, null, "tile-updated");
	}

	/**
	 * Toggles a segment on the top edge of the tile at the specified coordinates.
	 *
	 * @param i The row index.
	 * @param j The column index.
	 */
	private void toggleGarage(int i, int j, int segPos) {
		final Tile tile = this.level.getTile(j, i);

		// if (tile == null || tile.getEdge(segPos) == null) return; // In case of
		if (tile == null)
			return;

		QuadLineNode newNode = null;

		i *= 2;
		j *= 2;

		if (!(tile.getEdge(segPos) instanceof QuadLineGarageNode)) {
			switch (segPos) {
				case 0: {
					newNode = new QuadLineGarageNode(j - 1, i, false, SegmentType.ZERO);
					break;
				}
				case 1: {
					newNode = new QuadLineGarageNode(j, i - 1, false, SegmentType.ZERO);
					break;
				}
				case 2: {
					newNode = new QuadLineGarageNode(j + 1, i, false, SegmentType.ZERO);
					break;
				}
				case 3: {
					newNode = new QuadLineGarageNode(j, i + 1, false, SegmentType.ZERO);
					break;
				}
			}
			;
		}

		if (tile.getEdge(segPos) instanceof QuadLineGarageNode) {
			switch (segPos) {
				case 0: {
					newNode = new QuadLineNode(j - 1, i);
					break;
				}
				case 1: {
					newNode = new QuadLineNode(j, i - 1);
					break;
				}
				case 2: {
					newNode = new QuadLineNode(j + 1, i);
					break;
				}
				case 3: {
					newNode = new QuadLineNode(j, i + 1);
					break;
				}
			}
			;
		}

		this.level.replaceNode(newNode);
		tile.setEdge(segPos, newNode);

		notifyObservers(this, null, "tile-updated");
	}

	/**
	 * Toggles a segment on the top edge of the tile at the specified coordinates.
	 *
	 * @param i The row index.
	 * @param j The column index.
	 */
	public void toggleSegmentUp(int i, int j) {
		this.toggleSegment(i, j, 0);
	}

	/**
	 * Toggles a segment on the right edge of the tile at the specified coordinates.
	 * 
	 * @param i
	 * @param j
	 */
	public void toggleSegmentRight(int i, int j) {
		this.toggleSegment(i, j, 3);
	}

	/**
	 * Toggles a segment on the bottom edge of the tile at the specified
	 * coordinates.
	 * 
	 * @param i
	 * @param j
	 */
	public void toggleSegmentBottom(int i, int j) {
		this.toggleSegment(i, j, 2);
	}

	/**
	 * Toggles a segment on the left edge of the tile at the specified coordinates.
	 * 
	 * @param i
	 * @param j
	 */
	public void toggleSegmentLeft(int i, int j) {
		this.toggleSegment(i, j, 1);
	}

	/**
	 * Toggles a garage on the top edge of the tile at the specified coordinates.
	 * 
	 * @param i
	 * @param j
	 */
	public void toggleGarageUp(int i, int j) {
		this.toggleGarage(i, j, 0);
	}

	/**
	 * Toggles a garage on the right edge of the tile at the specified coordinates.
	 * 
	 * @param i
	 * @param j
	 */
	public void toggleGarageBottom(int i, int j) {
		this.toggleGarage(i, j, 2);
	}

	/**
	 * Toggles a garage on the bottom edge of the tile at the specified coordinates.
	 * 
	 * @param i
	 * @param j
	 */
	public void toggleGarageRight(int i, int j) {
		this.toggleGarage(i, j, 3);
	}

	/**
	 * Toggles a garage on the left edge of the tile at the specified coordinates.
	 * 
	 * @param i
	 * @param j
	 */
	public void toggleGarageLeft(int i, int j) {
		this.toggleGarage(i, j, 1);
	}

	/**
	 * Deletes adjacent garages around the tile at the specified coordinates.
	 *
	 * @param i The row index.
	 * @param j The column index.
	 */
	public void deleteAdjascentGarages(int i, int j) {
		final Tile tile = this.level.getTile(j, i);
		Tile adjascentTile = null;

		if (tile == null)
			return;

		int size = this.level.getSize();

		if (j - 1 >= 0) {
			adjascentTile = this.level.getTile(j - 1, i);
			if (adjascentTile == null)
				this.level.replaceNode(new QuadLineNode(j * 2 - 1, i * 2));
		}
		if (j + 1 < size) {
			adjascentTile = this.level.getTile(j + 1, i);
			if (adjascentTile == null)
				this.level.replaceNode(new QuadLineNode(j * 2 + 1, i * 2));
		}
		if (i - 1 >= 0) {
			adjascentTile = this.level.getTile(j, i - 1);
			if (adjascentTile == null)
				this.level.replaceNode(new QuadLineNode(j * 2, i * 2 - 1));
		}
		if (i + 1 < size) {
			adjascentTile = this.level.getTile(j, i + 1);
			if (adjascentTile == null)
				this.level.replaceNode(new QuadLineNode(j * 2, i * 2 + 1));
		}

		if (adjascentTile != null) {
			adjascentTile.setEdge(0, new QuadLineNode(j * 2 - 1, i * 2));
			adjascentTile.setEdge(1, new QuadLineNode(j * 2, i * 2 - 1));
			adjascentTile.setEdge(2, new QuadLineNode(j * 2 + 1, i * 2));
			adjascentTile.setEdge(3, new QuadLineNode(j * 2, i * 2 + 1));
		}
	}

	/**
	 * Deletes adjacent segments around the tile at the specified coordinates.
	 *
	 * @param i The row index.
	 * @param j The column index.
	 */
	public void deleteAdjascentSegments(int i, int j) {
		final Tile tile = this.level.getTile(j, i);
		Tile adjascentTile = null;

		if (tile == null)
			return;

		int size = this.level.getSize();

		if (j - 1 >= 0) {
			adjascentTile = this.level.getTile(j - 1, i);
			if (adjascentTile == null)
				tile.getEdge(0).setContent(null);
		}

		if (i + 1 < size) {
			adjascentTile = this.level.getTile(j, i + 1);
			if (adjascentTile == null)
				tile.getEdge(3).setContent(null);
		}

		if (j + 1 < size) {
			adjascentTile = this.level.getTile(j + 1, i);
			if (adjascentTile == null)
				tile.getEdge(2).setContent(null);
		}

		if (i - 1 >= 0) {
			adjascentTile = this.level.getTile(j, i - 1);
			if (adjascentTile == null)
				tile.getEdge(1).setContent(null);
		}
	}

	/**
	 * Deletes the tile at the specified coordinates and removes adjacent segments
	 * and garages.
	 *
	 * @param i The row index.
	 * @param j The column index.
	 */
	public void deleteTile(int i, int j) {
		this.deleteAdjascentSegments(i, j);
		this.deleteAdjascentGarages(i, j);
		this.level.setTile(null, j, i);

		notifyObservers(this, null, "tile-updated");
	}

	/**
	 * Saves the current level to a JSON file in the editor levels directory.
	 *
	 * @param fileName The name of the file (without extension).
	 */
	public void saveLevel(String fileName) {
		this.level.save(fileName, this.level.getTiles());
	}

	/**
	 * Sets the currently selected tile type for placement.
	 *
	 * @param dirType The direction type of the tile.
	 * @param tile    The class of the tile to set.
	 */
	public void setCurrentTile(Class<? extends Tile> tile, Tile.DirectionType dirType) {
		this.currentTile = tile;
		this.currentDirectionType = dirType;
		notifyObservers(this, null, "current-tile-updated");
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}