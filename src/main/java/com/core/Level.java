package com.core;

import com.util.Observable;
import com.util.Observer;
import com.util.json.JSONFileManager;
import com.util.Verbose;

import com.core.graph.*;
import com.core.segments.Segment;
import com.core.tiles.*;
import com.core.tiles.Tile.Direction;
import com.model.UndoRedoModel;

import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Level implements Observable, Verbose {
	private Tile[][] tiles;
	private Graph graph;
	private UndoRedoModel undoRedo;

	public UndoRedoModel getUndoRedoModel() {
		return this.undoRedo;
	}
	
	private final List<Observer> observers = new ArrayList<>();

	public Level(int n) {
		this.tiles = new Tile[n][n];
		this.graph = new Graph();
		this.undoRedo = new UndoRedoModel(this.graph);
		this.log("New level created.");
	}

	public Graph getGraph() {
		return this.graph;
	}

	public int getSize() {
		return tiles.length;
	}

	public Tile getTile(int i, int j) {
		return tiles[i][j];
	}

	/**
	 * Adds a tile to the tiles matrix and all its edges to the graph
	 * It also avoids iterating throw the all tiles matrix
	 */
	private void addTile(Tile tile) {
		if (tile instanceof RotationTile)
			tile = (RotationTile) tile;
		if (tile instanceof TranslationTile)
			tile = (TranslationTile) tile;
		if (tile instanceof LinkedRotationTile)
			tile = (LinkedRotationTile) tile;

		// We multiply by 2 to have integers manipulation in graph nodes coordinates
		final int i = tile.getIPos() * 2;
		final int j = tile.getJPos() * 2;

		// Add tile to tiles matrix
		this.tiles[i / 2][j / 2] = tile;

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


	// TODO : Optimisez pour pas faire deux fois la boucle
	public void createLevel(int levelNumber) {
		JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");

		int index = 1;
		while (true) {
			String baseKey = "tile" + index;
			if (reader.read(baseKey + ".i") == null) {
				break;
			}

			int i = (int) reader.read(baseKey + ".i");
			int j = (int) reader.read(baseKey + ".j");
			String tileType = (String) reader.read(baseKey + ".tiletype");
			Integer direction = (Integer) reader.read(baseKey + ".direction");

			if (tileType == null || direction == null) {
				throw new RuntimeException("Invalid tile data in level file.");
			}

			Tile newTile = null;

			if ("translation".equals(tileType)) {
				newTile = new TranslationTile(i, j, 4, Direction.fromInt(direction));
			} else if ("rotation".equals(tileType)) {
				newTile = new RotationTile(i, j, 4);
			} else if ("inert".equals(tileType)) {
				newTile = new Tile(i, j, 4);
			} else if ("linked_rotation".equals(tileType)) {
				newTile = new LinkedRotationTile(i, j, 4, null); // On met `null` temporairement
			}

			if (newTile != null) {
				this.addTile(newTile);
			}

			index++;
		}

		// **Deuxième boucle pour relier les LinkedTiles**
		index = 1;
		while (true) {
			String baseKey = "tile" + index;
			if (reader.read(baseKey + ".i") == null) {
				break;
			}

			int i = (int) reader.read(baseKey + ".i");
			int j = (int) reader.read(baseKey + ".j");

			Integer linkedTo = (Integer) reader.read(baseKey + ".linkedTo");
			if (linkedTo != null && this.tiles[i][j] instanceof LinkedRotationTile) {
				int linkedI = (int) reader.read("tile" + linkedTo + ".i");
				int linkedJ = (int) reader.read("tile" + linkedTo + ".j");

				Tile linkedTile = this.tiles[linkedI][linkedJ];
				if (linkedTile != null) {
					((LinkedRotationTile) this.tiles[i][j]).setLinkedTile(linkedTile);
				}
			}

			index++;
		}

		int segmentX = (int) reader.read("Segment.x");
		int segmentY = (int) reader.read("Segment.y");

		this.placeSegment(segmentX, segmentY);
		this.bindTiles();
	}

	private void placeSegment(int x, int y) {
		Node targetNode = this.graph.getNodeByCoords(x, y);

		if (targetNode != null) {
			targetNode.setSegment(new Segment(1, false)); // On place le segment
		} else {
			throw new RuntimeException("No node found at (" + x + ", " + y + ")");
		}
	}

	public void createLinkedTestLevel() {
		if (this.tiles.length != 4) {
			throw new RuntimeException("Cannot create test level for rotation with more or less than 3 tiles.");
		}
		System.out.println("Creating test level with Linked Tiles...");

		Tile t1 = new Tile(1, 2, 4);
		TranslationTile t2 = new TranslationTile(2, 2, 4, Tile.Direction.RIGHT);
		LinkedRotationTile t3 = new LinkedRotationTile(3, 2, 4, t1);

		this.addTile(t1);
		this.addTile(t2);
		this.addTile(t3);

		this.bindTiles();
	}

	public void execLinkedTest(UndoRedoModel undoRedo) {
		System.out.println("Executing test on LinkedRotationTile...");
		this.getTile(3, 2 ).execute(graph, undoRedo);
	}

	public void execTest(UndoRedoModel undoRedo) {
		this.graph.execute(new GraphLabel(2 * 2, 2 * 2, GraphLabel.Action.DIRECT_ROTATION), undoRedo);

	}

	public void execute(int i, int j, UndoRedoModel undoRedo) {
		if (this.tiles[i][j] == null) {
			System.out.println("No tile");
			return;
		}

		this.tiles[i][j].execute(this.graph, undoRedo);
	}

	private void bindTiles() {
		this.log("Binding tiles.");

		for (int i = 0; i < this.tiles.length; i++) {
			for (int j = 0; j < this.tiles.length; j++) {
				if (this.tiles[i][j] == null)
					continue;

				this.tiles[i][j].bind(this.graph);
			}
		}
	}

	// Displaying methods
	public void display() {
		this.log("Displaying current level in console :");

		for (int i = 0; i < this.tiles.length; i++) {
			for (int j = 0; j < this.tiles.length; j++) {
				if (this.tiles[i][j] == null)
					continue;

				this.tiles[i][j].display();
			}
		}
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

}

