package com.core.tiles.behaviour;

import com.core.tiles.Tile;

public interface Rotatable {
	public Tile.Direction getDirection();
	public void setDirection(Tile.Direction dir);

	default void rotateRight() {
		switch (this.getDirection()) {
			case UP -> this.setDirection(Tile.Direction.RIGHT);
			case RIGHT -> this.setDirection(Tile.Direction.DOWN);
			case DOWN -> this.setDirection(Tile.Direction.LEFT);
			case LEFT -> this.setDirection(Tile.Direction.UP);
		}
	}

	default void rotateLeft() {
		switch (this.getDirection()) {
			case UP -> this.setDirection(Tile.Direction.LEFT);
			case LEFT -> this.setDirection(Tile.Direction.DOWN);
			case DOWN -> this.setDirection(Tile.Direction.RIGHT);
			case RIGHT -> this.setDirection(Tile.Direction.UP);
		}
	}
}