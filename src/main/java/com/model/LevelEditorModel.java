package com.model;

// Own packages utils
import com.util.Observer;
import com.util.Observable;

// Own packages core
import com.core.tiles.*;
import com.core.tiles.behaviour.Rotatable;

// Java utils
import java.util.ArrayList;
import java.util.List;

public class LevelEditorModel implements Observable {
	private final List<Observer> observers = new ArrayList<>();

	private Tile[][] tiles;
	private final int size = 7;

	private Class<? extends Tile> currentTile;

	public LevelEditorModel() {
		this.tiles = new Tile[this.size][this.size];
	}

	// Getters
	public int getSize() { return this.size; }

	public Tile[][] getTiles() { return this.tiles; }
	
	public Tile getTile(int i, int j) { return this.tiles[i][j]; }

	// Setters
	public void setTile(int i, int j) {
		if (currentTile == null) return;

		try {
			this.tiles[i][j] = currentTile.getConstructor(int.class, int.class, int.class)
			.newInstance(i, j, this.size);
			
			notifyObservers(this, this.tiles, "tile-updated");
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
		if (this.tiles[i][j] instanceof Rotatable) {
			((Rotatable) this.tiles[i][j]).rotateRight();
			notifyObservers(this, null, "tile-updated");
		}
	}

	public void rotateTileLeft(int i, int j) {
		if (this.tiles[i][j] instanceof Rotatable) {
			((Rotatable) this.tiles[i][j]).rotateLeft();
			notifyObservers(this, null, "tile-updated");
		}
	}

	public void toogleSegmentUp(int i, int j) { }
	public void toogleSegmentRight(int i, int j) { }
	public void toogleSegmentBottom(int i, int j) { }
	public void toogleSegmentLeft(int i, int j) { }

	public void deleteTile(int i, int j) {
		this.tiles[i][j] = null;
		notifyObservers(this, null, "tile-updated");
	}

	// Observable interface
	@Override
	public List<Observer> getObservers() { return observers; }
}