package com.core;

import com.util.Observable;

import com.core.segments.Segment;

import java.util.ArrayList;

import com.util.graph.*;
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
		QuadLineNode centralNode = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i, j))
        .orElseGet(() -> new QuadLineNode(i, j));

		QuadLineNode node0 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i - 1, j))
		.orElseGet(() -> new QuadLineNode(i - 1, j));

		QuadLineNode node1 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i, j - 1))
		.orElseGet(() -> new QuadLineNode(i, j - 1));

		QuadLineNode node2 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i + 1, j))
		.orElseGet(() -> new QuadLineNode(i + 1, j));

		QuadLineNode node3 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i, j + 1))
		.orElseGet(() -> new QuadLineNode(i, j + 1));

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
		// this.addTile(new TranslationTile(1, 2, 4, Tile.Direction.DOWN));

		// this.addTile(new TranslationTile(2, 1, 4, Tile.Direction.RIGHT));
		this.addTile(new RotationTile(2, 2, 4));

		RotationTile rotationTile = new RotationTile(3, 2, 4);
		this.addTile(rotationTile);

		rotationTile.setGarage(0);
		// this.addTile(new TranslationTile(2, 3, 4, Tile.Direction.LEFT));
		
		// this.addTile(new TranslationTile(3, 2, 4, Tile.Direction.UP));

		this.bindTiles();

		this.displaySolution(this.solve(3));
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

		if (this.graph.isValid() || this.graph.isValidSolution(currentPath)) return currentPath;

		for (GraphLabel path : this.graph.getPossibleMoves()) {
			currentPath.add(path);

			final ArrayList<GraphLabel> result = this.backtrack(currentPath, possiblePaths, depth - 1);
			if (result != null) return result;

			currentPath.remove(currentPath.size() - 1);
		}

		return null;
	}

	public GraphLabel[] solve(int depth) {
		if (depth < 1) return null;

		// Get possible paths
		final GraphLabel[] possiblePaths = null;

		ArrayList<GraphLabel> solution = this.backtrack(new ArrayList<>(), possiblePaths, depth);
        return (solution != null) ? solution.toArray(new GraphLabel[0]) : null;
	}

	// Displaying methods
	public void displaySolution(GraphLabel[] solution) {
		System.out.println("SOLUTION:");

		for (GraphLabel label : solution) {
			System.out.println("\t- " + label.toString());
		}
	}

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
