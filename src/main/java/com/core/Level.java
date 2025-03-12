package com.core;

import com.util.Observable;
import com.util.json.JSONFileManager;
import com.util.Verbose;

import com.core.graph.*;
import com.core.tiles.*;
import com.core.tiles.Tile.Direction;

import java.util.Optional;

public class Level implements Observable, Verbose {
	private Tile[][] tiles;
	private Graph graph;

	public Level(int n) {
		this.tiles = new Tile[n][n];
		this.graph = new Graph();

		this.log("New level created.");
	}

	public Graph getGraph(){
		return this.graph;
	}

	public int getSize() {
		return tiles.length;
	}

	public Tile getTile(int i , int j){
		return tiles[i][j];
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
		Node node0 = Optional.ofNullable(this.graph.getNodeByCoords(i - 1, j))
			.orElseGet(() -> new Node(i - 1, j));

		Node node1 = Optional.ofNullable(this.graph.getNodeByCoords(i, j - 1))
			.orElseGet(() -> new Node(i, j - 1));

		Node node2 = Optional.ofNullable(this.graph.getNodeByCoords(i + 1, j))
			.orElseGet(() -> new Node(i + 1, j));

		Node node3 = Optional.ofNullable(this.graph.getNodeByCoords(i, j + 1))
			.orElseGet(() -> new Node(i, j + 1));

		this.graph.addNodes(node0, node1, node2, node3);
		tile.addEdges(node0, node1, node2, node3);
	}


	public void createTestLevel(int levelNumber) {
		JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");
		if (this.tiles.length != (int) reader.read("nmb") ) {
			throw new RuntimeException("Cannot create test level with more or less than 5 tiles.");
		}
		int index = 1;
		while (true) {

			String baseKey = "tile" + index;
			System.out.println(index);
			if(reader.read(baseKey + ".i") == null) {
				break;
			}

			int i = (int) reader.read(baseKey + ".i");
			int j = (int) reader.read(baseKey + ".j");
			String tileType = (String) reader.read(baseKey + ".tiletype");
			Integer direction = (Integer) reader.read(baseKey + ".direction");

			if (tileType == null || direction == null || i == 0 || j == 0) {
				throw new RuntimeException("Invalid tile data in level file.");
			}

			if ("translation".equals(tileType)) {
				this.addTile(new TranslationTile(i, j, 4, Direction.fromInt(direction)));
			} 
			else if ("rotation".equals(tileType)) {
				this.addTile(new RotationTile(i, j, 4));
			}
			index++;
		}
		this.bindTiles();

		/* Level created:
		 *   ⋁
		 * > ◯ <
		 *   ⋀
		*/
		
		// this.addTile(new TranslationTile(1, 2, 4, Tile.Direction.DOWN));

		// this.addTile(new TranslationTile(2, 1, 4, Tile.Direction.RIGHT));
		// this.addTile(new RotationTile(2, 2, 4));
		// this.addTile(new TranslationTile(2, 3, 4, Tile.Direction.LEFT));
		
		// this.addTile(new TranslationTile(3, 2, 4, Tile.Direction.UP));

		// this.bindTiles();
	}

	// Level logic
	public void execTest() {
		this.graph.execute(new GraphLabel(2 * 2, 2 * 2, GraphLabel.Action.DIRECT_ROTATION));
	}

	private void bindTiles() {
		this.log("Binding tiles.");

		for (int i = 0; i < this.tiles.length; i++) {
			for (int j = 0; j < this.tiles.length; j++) {
				if (this.tiles[i][j] == null) continue;

				this.tiles[i][j].bind(this.graph);
			}
		}
	}

	// Displaying methods
	public void display() {
		this.log("Displaying current level in console :");

		for (int i = 0; i < this.tiles.length; i++) {
			for (int j = 0; j < this.tiles.length; j++) {
				if (this.tiles[i][j] == null) continue;

				this.tiles[i][j].display();
			}
		}
	}
}
