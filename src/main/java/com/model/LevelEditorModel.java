package com.model;

// Own packages utils
import com.util.Observer;
import com.util.Observable;

// Own packages core
import com.core.Level;
import com.core.tiles.*;
import com.core.tiles.behaviour.Rotatable;

// Java utils
import java.util.ArrayList;
import java.util.List;

public class LevelEditorModel implements Observable {
	private final List<Observer> observers = new ArrayList<>();

	private Level level;
	private final int size = 7;

	private Class<? extends Tile> currentTile;

	public LevelEditorModel() {
		this.level = new Level(this.size);
	}

	public LevelEditorModel(int levelNumber) {
		this.level = new Level(this.size);
		this.level.createLevel(levelNumber);
	}

	// Getters
	public int getSize() { return this.size; }
	
	public Tile getTile(int i, int j) { return this.level.getTile(i, j); }

	// Setters
	public void setTile(int i, int j) {
		if (currentTile == null) return;

		try {
			this.level.setTile(
				currentTile
				.getConstructor(int.class, int.class, int.class)
				.newInstance(i * 2, j * 2, this.size),

				i,
				j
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
		if (this.level.getTile(i, j) instanceof Rotatable) {
			((Rotatable) this.level.getTile(i, j)).rotateRight();
			notifyObservers(this, null, "tile-updated");
		}
	}

	public void rotateTileLeft(int i, int j) {
		if (this.level.getTile(i, j) instanceof Rotatable) {
			((Rotatable) this.level.getTile(i, j)).rotateLeft();
			notifyObservers(this, null, "tile-updated");
		}
	}

	public void toogleSegmentUp(int i, int j) { }
	public void toogleSegmentRight(int i, int j) { }
	public void toogleSegmentBottom(int i, int j) { }
	public void toogleSegmentLeft(int i, int j) { }

	public void deleteTile(int i, int j) {
		this.level.setTile(null, i, j);
		notifyObservers(this, null, "tile-updated");
	}

	// Observable interface
	@Override
	public List<Observer> getObservers() { return observers; }
}