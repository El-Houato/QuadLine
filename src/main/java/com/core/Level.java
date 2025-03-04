package com.core;

import com.util.Observable;

import com.core.segments.Segment;

import java.util.ArrayList;

import com.core.graph.*;
import com.core.tiles.*;

import java.util.Optional;

public class Level implements Observable {
	private Tile[][] tiles;
	private QuadLineGraph graph;

	public Level(int n) {
		this.tiles = new Tile[n][n];
		this.graph = new QuadLineGraph();
	}

	public QuadLineGraph getGraph(){
		return this.graph;
	}

	public int getSize() { return tiles.length; }

	public Tile getTile(int i , int j){ return tiles[i][j]; }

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
		Node<Segment> centralNode = Optional.ofNullable(this.graph.getNodeByCoords(i, j))
        .orElseGet(() -> new Node<Segment>(i, j));

		Node<Segment> node0 = Optional.ofNullable(this.graph.getNodeByCoords(i - 1, j))
		.orElseGet(() -> new Node<Segment>(i - 1, j));

		Node<Segment> node1 = Optional.ofNullable(this.graph.getNodeByCoords(i, j - 1))
		.orElseGet(() -> new Node<Segment>(i, j - 1));

		Node<Segment> node2 = Optional.ofNullable(this.graph.getNodeByCoords(i + 1, j))
		.orElseGet(() -> new Node<Segment>(i + 1, j));

		Node<Segment> node3 = Optional.ofNullable(this.graph.getNodeByCoords(i, j + 1))
		.orElseGet(() -> new Node<Segment>(i, j + 1));

		this.graph.addNodes(centralNode, node0, node1, node2, node3);
		tile.addEdges(centralNode, node0, node1, node2, node3);

		System.out.println("[DEBUG] Création du Node : (" + i + ", " + j + ")");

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

	/**
	 * Level solver method:
	 * This method is implemented following the back-traching 
	 * algorithm and some memoisation, increasing the solver efficiency.
	*/

	private ArrayList<GraphLabel> backtrack(ArrayList<GraphLabel> currentPath, GraphLabel[] possiblePaths, int depth) {
		if (depth == 0) return currentPath;

		// if (/* isValid */) return currentPath;

		// Get all possible paths
		for (int i = 0; i < 10; i++) {
			// Add path to the list
			// Call back
			this.backtrack(currentPath, possiblePaths, depth - 1);
			// Pop element
		}

		return null;
	}

	public GraphLabel[] solve(int depth) {
		if (depth < 1) return null;

		// Get possible paths
		final GraphLabel[] possiblePaths = null;

		return this.backtrack(new ArrayList<GraphLabel>(), possiblePaths, depth).toArray(new GraphLabel[0]);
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
