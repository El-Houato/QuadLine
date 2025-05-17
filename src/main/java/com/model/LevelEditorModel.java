package com.model;

// Own packages utils
import com.util.Observer;
import com.util.Observable;

// Own packages core
import com.core.Level;
import com.core.graph.QuadLineNode;
import com.core.graph.QuadLineGarageNode;
import com.core.tiles.*;
import com.core.tiles.behaviour.Rotatable;
import com.core.segments.*;

// Java utils
import java.util.ArrayList;
import java.util.List;

public class LevelEditorModel implements Observable {
	private final List<Observer> observers = new ArrayList<>();

	private Level level;
	private final int size = 5;

	private Class<? extends Tile> currentTile;
	private Tile.DirectionType currentDirectionType = null;

	public LevelEditorModel() {
		this.level = new Level(this.size);
	}

	public LevelEditorModel(int levelNumber) {
		this.level = new Level(this.size);
		this.level.createLevel(levelNumber);
	}

	// Getters
	public int getSize() { return this.size; }
	
	public Tile getTile(int i, int j) { return this.level.getTile(j, i); }

	// Setters
	public void setTile(int i, int j) {
		if (currentTile == null) return;

		try {
			Tile tile;
			if (currentTile == RotationTile.class) {
				tile = new RotationTile(j, i, this.size, this.currentDirectionType);
			} else {
				tile = currentTile.getConstructor(int.class, int.class, int.class).newInstance(j, i, this.size);
			}
			this.level.addTile(
				tile,
				new boolean[][]{{false, false}, {false, false}, {false, false}, {false, false}},
				new int[]{0, 0, 0, 0}
			);
			notifyObservers(this, null, "tile-updated");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Level editor logic
	public void setCurrentTile(Class<? extends Tile> tile) {
		this.currentTile = tile;
		notifyObservers(this, null, "current-tile-updated");
	}

	public void rotateTileRight(int i, int j) {
		if (this.level.getTile(j, i) instanceof Rotatable) {
			((Rotatable) this.level.getTile(j, i)).rotateRight();
			notifyObservers(this, null, "tile-updated");
		}
	}

	public void rotateTileLeft(int i, int j) {
		if (this.level.getTile(j, i) instanceof Rotatable) {
			((Rotatable) this.level.getTile(j, i)).rotateLeft();
			notifyObservers(this, null, "tile-updated");
		}
	}

	private void toggleSegment(int i, int j, int segPos) {
		final Tile tile = this.level.getTile(j, i);

		// if (tile == null || tile.getEdge(segPos) == null) return; // In case of
		if (tile == null) return;

		if (tile.getEdge(segPos).getCurrentContent() != null) tile.getEdge(segPos).setContent(null);
		else tile.getEdge(segPos).setContent(new Segment(SegmentType.ZERO, false));

		notifyObservers(this, null, "tile-updated");
	}

	private void toggleGarage(int i, int j, int segPos) {
		final Tile tile = this.level.getTile(j, i);

		// if (tile == null || tile.getEdge(segPos) == null) return; // In case of
		if (tile == null) return;

		QuadLineNode newNode = null;

		i *= 2; j *= 2;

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
			};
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
			};
		} 

		this.level.replaceNode(newNode);
		tile.setEdge(segPos, newNode);

		notifyObservers(this, null, "tile-updated");
	}

	public void toggleSegmentUp(int i, int j) {
		this.toggleSegment(i, j, 0);
	}

	public void toggleSegmentRight(int i, int j) {
		this.toggleSegment(i, j, 3);
	}

	public void toggleSegmentBottom(int i, int j) {
		this.toggleSegment(i, j, 2);
	}

	public void toggleSegmentLeft(int i, int j) {
		this.toggleSegment(i, j, 1);
	}

	//TODO: Implement garage toggle
	public void toggleGarageUp(int i, int j) {
		this.toggleGarage(i, j, 0);
	}

	//TODO: Implement garage toggle
	public void toggleGarageBottom(int i, int j) {
		this.toggleGarage(i, j, 2);
	}

	//TODO: Implement garage toggle
	public void toggleGarageRight(int i, int j) {
		this.toggleGarage(i, j, 3);
	}

	//TODO: Implement garage toggle
	public void toggleGarageLeft(int i, int j) {
		this.toggleGarage(i, j, 1);
	}

	public void deleteAdjascentGarages(int i, int j) {
		// Delete all garages around the tile if there is no tile around

		final Tile tile = this.level.getTile(j, i);
		Tile adjascentTile = null;

		if (tile == null) return;

		int size = this.level.getSize();

		// Up
		if (j - 1 >= 0) {
			adjascentTile = this.level.getTile(j - 1, i);
			if (adjascentTile == null) this.level.replaceNode(new QuadLineNode(j*2 - 1, i*2));
		}

		// Right
		if (i + 1 < size) {
			adjascentTile = this.level.getTile(j, i - 1);
			if (adjascentTile == null) this.level.replaceNode(new QuadLineNode(j*2, i*2 - 1));
		}

		// Down
		if (j + 1 < size) {
			adjascentTile = this.level.getTile(j + 1, i);
			if (adjascentTile == null) this.level.replaceNode(new QuadLineNode(j*2 + 1, i*2));
		}

		// Left
		if (i - 1 >= 0) {
			adjascentTile = this.level.getTile(j, i + 1);
			if (adjascentTile == null) this.level.replaceNode(new QuadLineNode(j*2, i*2 + 1));
		}
	}

	public void deleteAdjascentSegments(int i, int j) {
		// Delete all segments around the tile if there is no tile around

		final Tile tile = this.level.getTile(j, i);
		Tile adjascentTile = null;

		if (tile == null) return;

		int size = this.level.getSize();

		// Up
		if (j - 1 >= 0) {
			adjascentTile = this.level.getTile(j - 1, i);
			if (adjascentTile == null) tile.getEdge(0).setContent(null);
		}

		// Right
		if (i + 1 < size) {
			adjascentTile = this.level.getTile(j, i + 1);
			if (adjascentTile == null) tile.getEdge(3).setContent(null);
		}

		// Down
		if (j + 1 < size) {
			adjascentTile = this.level.getTile(j + 1, i);
			if (adjascentTile == null) tile.getEdge(2).setContent(null);
		}

		// Left
		if (i - 1 >= 0) {
			adjascentTile = this.level.getTile(j, i - 1);
			if (adjascentTile == null) tile.getEdge(1).setContent(null);
		}
	}

	public void deleteTile(int i, int j) {
		// FIRST: Delete adjascents segments
		// SECOND: Delete tile

		this.deleteAdjascentSegments(i, j);
		this.deleteAdjascentGarages(i, j);
		this.level.setTile(null, j, i);

		notifyObservers(this, null, "tile-updated");
	}

	public void saveLevel(String fileName) {
		this.level.save(fileName, this.level.getTiles());
	}

	public void setCurrentTile(Class<? extends Tile> tile, Tile.DirectionType dirType) {
		this.currentTile = tile;
		this.currentDirectionType = dirType;
		notifyObservers(this, null, "current-tile-updated");
	}

	// Observable interface
	@Override
	public List<Observer> getObservers() { return observers; }
}