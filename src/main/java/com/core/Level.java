package com.core;

import com.util.Observable;

import com.core.graph.*;
import com.core.tiles.*;

public class Level extends Observable {
	private Tile[][] tiles;
	private Graph graph;

	public Level(int n) {
		this.tiles = new Tile[n][n];
		this.graph = new Graph();
	}

	/** Adds a tile to the tiles matrix and all its edges to the graph
	 * It also avoids iterating throw the all tiles matrix
	*/
	private void addTile(Tile tile) {
		if (tile instanceof RotationTile) tile = (RotationTile) tile;
		if (tile instanceof TranslationTile) tile = (TranslationTile) tile;

		// We multiply by 2 to have integers manipulation in graph nodes coordinates
		final int i = tile.getIPos() * 2;
		final int j = tile.getJPos() * 2;

		// Add tile to tiles matrix
		this.tiles[i/2][j/2] = tile;

		// Add edges to graph
		// To avoid any bugs, we do not have to reverse cordinates (i, j) -> (j, i)
		final Node node0 = new Node(i - 1, j);
		final Node node1 = new Node(i, j - 1);
		final Node node2 = new Node(i + 1, j);
		final Node node3 = new Node(i, j + 1);

		this.graph.addNodes(node0, node1, node2, node3);
		tile.addEdges(node0, node1, node2, node3);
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
		this.addTile(new TranslationTile(1, 2, 4, Tile.Direction.DOWN));

		this.addTile(new TranslationTile(2, 1, 4, Tile.Direction.RIGHT));
		this.addTile(new RotationTile(2, 2, 4));
		this.addTile(new TranslationTile(2, 3, 4, Tile.Direction.LEFT));
		
		this.addTile(new TranslationTile(3, 2, 4, Tile.Direction.UP));

		this.bindTiles();
	}

	// Level logic
	private void bindTiles() {
		for (int i = 0; i < this.tiles.length; i++) {
			for (int j = 0; j < this.tiles.length; j++) {
				if (this.tiles[i][j] == null) continue;

				this.tiles[i][j].bind(this.graph);
			}
		}
	}

	// Displaying methods
	public void display() {
		System.out.println("Displaying current level in console:");
		for (int i = 0; i < this.tiles.length; i++) {
			for (int j = 0; j < this.tiles.length; j++) {
				if (this.tiles[i][j] == null) continue;

				this.tiles[i][j].display();
			}
		}
	}
}
