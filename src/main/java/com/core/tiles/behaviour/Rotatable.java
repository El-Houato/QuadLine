package com.core.tiles.behaviour;

import com.core.tiles.Tile;

public interface Rotatable {
	public Tile.Direction getDirection();

	public void setDirection(Tile.Direction dir);

	default void rotateRight() {
		switch (this.getDirection()) {
			case UP: {
				this.setDirection(Tile.Direction.RIGHT);
				break;
			}
			case RIGHT: {
				this.setDirection(Tile.Direction.DOWN);
				break;
			}
			case DOWN: {
				this.setDirection(Tile.Direction.LEFT);
				break;
			}
			case LEFT: {
				this.setDirection(Tile.Direction.UP);
				break;
			}
		}
	}

	default void rotateLeft() {
		switch (this.getDirection()) {
			case UP: {
				this.setDirection(Tile.Direction.LEFT);
				break;
			}
			case LEFT: {
				this.setDirection(Tile.Direction.DOWN);
				break;
			}
			case DOWN: {
				this.setDirection(Tile.Direction.RIGHT);
				break;
			}
			case RIGHT: {
				this.setDirection(Tile.Direction.UP);
				break;
			}
		}
	}
}