package com.model;

// Own packages utils
import com.util.Observer;
import com.util.Observable;

// Own packages core
import com.core.tiles.*;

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

	public void setCurrentTile(Class<? extends Tile> tile) {
		this.currentTile = tile;
		notifyObservers(this, null, "current-tile-updated");
	}

	// Observable interface
	@Override
	public List<Observer> getObservers() { return observers; }
}