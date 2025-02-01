package com.core;

import com.util.Observable;

import com.core.tiles.*;

public class Level extends Observable {
	private Tile[][] tiles;

	public Level(int n) {
		this.tiles = new Tile[n][n];
	}

	// Level TEST
	public void createTestLevel() {
		if (this.tiles.length != 5) {
			throw new RuntimeException("Cannot create test level with more or less than 5 tiles.");
		}

		/* Level created: 
		 *   ⋁
		 * > ◯ <
		 *   ⋀
		*/
		this.tiles[1][2] = new TranslationTile(1, 2, 4, Tile.Direction.DOWN);

		this.tiles[2][1] = new TranslationTile(2, 1, 4, Tile.Direction.RIGHT);
		this.tiles[2][2] = new RotationTile(2, 2, 4);
		this.tiles[2][3] = new TranslationTile(2, 3, 4, Tile.Direction.LEFT);
		
		this.tiles[3][2] = new TranslationTile(3, 2, 4, Tile.Direction.UP);
	}

	// Level logic
	public void bindTiles() {
		for (int i = 0; i < this.tiles.length; i++) {
			for (int j = 0; j < this.tiles.length; j++) {
				if (this.tiles[i][j] == null) continue;

				// Bind every tile to the others using the tiles matrix
				this.tiles[i][j].bind(this.tiles);
			}
		}
	}
}
