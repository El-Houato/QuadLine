package com.core;

import com.core.tiles.Tile;

public class Level {
	private Tile[][] tiles;

	public Level(int n) {
		this.tiles = new Tile[n][n];
	}
}
