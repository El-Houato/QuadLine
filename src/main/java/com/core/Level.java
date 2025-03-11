package com.core;

import com.util.Observable;

import com.core.graph.*;
import com.core.tiles.*;

import java.util.Optional;

public class Level implements Observable {
	private Tile[][] tiles;
	private Graph graph;

	public Level(int n) {
		this.tiles = new Tile[n][n];
		this.graph = new Graph();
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
		if (tile instanceof LinkedRotationTile) tile = (LinkedRotationTile) tile;

		// We multiply by 2 to have integers manipulation in graph nodes coordinates
		final int i = tile.getIPos() * 2;
		final int j = tile.getJPos() * 2;

		// Add tile to tiles matrix
		this.tiles[i/2][j/2] = tile;
		System.out.println("tile : " + tile.getType()+ "tab pos :" + i/2 + " " + j/2);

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

		System.out.println(" coordone de node 0" + node0.getIPos()+ " " + node0.getJPos());
		System.out.println(" coordone de node 1" + node1.getIPos()+ " " + node1.getJPos());
		System.out.println(" coordone de node 2" + node2.getIPos()+ " " + node2.getJPos());
		System.out.println(" coordone de node 3" + node3.getIPos()+ " " + node3.getJPos());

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

	
	public void createLinkedTestLevel(){
		if (this.tiles.length != 4){
			throw new RuntimeException("Cannot create test level for rotation with more or less than 3 tiles.");
		}
		System.out.println("Creating test level with Linked Tiles...");
		
		Tile t1 = new Tile(1, 2, 4);
		TranslationTile t2 = new TranslationTile(2,2,4, Tile.Direction.RIGHT);
		LinkedRotationTile t3 = new LinkedRotationTile(3, 2, 4, t1);

		this.addTile(t1);
		this.addTile(t2);
		this.addTile(t3);

		this.bindTiles();
	}

	public void execLinkedTest() {
		System.out.println("Executing test on LinkedRotationTile...");
		//this.getTile(0, 1).execute(graph);
		//System.out.println("je lance l'exec a la tile 2 1");
		this.getTile(3, 2 ).execute(graph);
	}

	public void execTest() {
		this.graph.execute(new GraphLabel(2 * 2, 2 * 2, GraphLabel.Action.DIRECT_ROTATION));
	}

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
