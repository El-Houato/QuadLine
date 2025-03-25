package com.core;

import com.util.Observable;
import com.util.Observer;
import com.util.json.JSONFileManager;
import com.util.Verbose;

import com.core.segments.*;

import java.util.ArrayList;

import com.util.graph.*;
import com.core.graph.*;
import com.core.tiles.*;
import com.core.tiles.Tile.Direction;
import com.model.UndoRedoModel;

import java.util.List;
import java.util.Optional;

/**
 * Describes an in game Level (instantiated by the GameModel)
 * 
 * @author Maxence ABRILE
 * @author Mohammed IBRIR
 * @author Marc YOUNAN
 * @author Ouahid HOUAT
 * @author Sarah El MAHBOUB
 * @since 2025-03-22 
*/
public class Level implements Observable, Verbose {
	private Tile[][] tiles;
	private QuadLineGraph graph;
	private int levelNumber;
	private UndoRedoModel undoRedo;
	
	private final List<Observer> observers = new ArrayList<>();

	public Level(int n) {
		this.tiles = new Tile[n][n];
		this.graph = new QuadLineGraph();
		this.undoRedo = new UndoRedoModel(this.graph);
		this.log("New level created.");
	}

	public UndoRedoModel getUndoRedoModel() {
		return this.undoRedo;
	}

	public QuadLineGraph getGraph() {
		return this.graph;
	}

	public int getSize() {
		return tiles.length;
	}

	public Tile getTile(int i, int j) {
		return tiles[i][j];
	}

	public int getLevelNumber() {
		return this.levelNumber;
	}

	/**
	 * Adds every tile to the tiles matrix and appends every
	 * node (tile sides) to the graph.
	 * 
	 * @param tile Tile to be added.
	 * 
	 * @return void
	 * 
	 * @implNote Node coordinates are twice the tile ones.
	 * Each node is between two tiles. Tiles have integer coordinates,
	 * so to avoid node coordinates like (1, 0.5), all values are multiplied
	 * by 2, resulting in (2, 1). After node creation, no further calculations
	 * are needed to link a tile to its nodes.
	 * 
	 * <strong>WARNING!</strong> DO NOT add, permute, or delete any of the nodes 
	 * created below. Performing any of these actions may cause the algorithm to 
	 * fail and lead to critical bugs or fatal errors.
	 * 
	 * @author Maxence ABRILE
	 * @author Mohammed IBRIR
	 * @author Marc YOUNAN
	 * @author Ouahid HOUAT
	 * @author Sarah El MAHBOUB
	 * @since 2025-03-22 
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
		QuadLineNode node0 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i - 1, j))
				.orElseGet(() -> new QuadLineNode(i - 1, j));

		QuadLineNode node1 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i, j - 1))
				.orElseGet(() -> new QuadLineNode(i, j - 1));

		QuadLineNode node2 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i + 1, j))
				.orElseGet(() -> new QuadLineNode(i + 1, j));

		QuadLineNode node3 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i, j + 1))
				.orElseGet(() -> new QuadLineNode(i, j + 1));

		this.graph.addNodes(node0, node1, node2, node3);
		tile.addEdges(node0, node1, node2, node3);
	}
		
	public void createLevel(int levelNumber) {
		JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");
		this.levelNumber = levelNumber;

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

	/**
	 * Creates a test level to check the correctness of the game implementation.
	 * 
	 * @return void
	 * 
	 * @author 
	*/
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

		QuadLineGarageNode garage = new QuadLineGarageNode(6, 3);

		this.graph.replaceNode(garage);
		rotationTile.setEdge(1, garage);

		// this.addTile(new TranslationTile(2, 3, 4, Tile.Direction.LEFT));
		
		// this.addTile(new TranslationTile(3, 2, 4, Tile.Direction.UP));

		this.bindTiles();

		this.displaySolution(this.solve(3));
	}

	private void placeSegment(int x, int y) {
		Node targetNode = this.graph.getNodeByCoords(x, y);

		if (targetNode != null) {
			targetNode.setContent(new Segment(SegmentType.ONE, false)); // On place le segment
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

	/**
	 * Executes level with a test action.
	 * 
	 * @return void
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	*/
	public void execTest() {
		this.graph.execute(new GraphLabel(2 * 2, 2 * 2, GraphLabel.Action.DIRECT_ROTATION), null);
	}

	/**
	 * Executes level
	 * 
	 * @return void
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	*/
	public void execute(int y, int x, UndoRedoModel u) {
		this.tiles[y][x].execute(this.graph, u);
		// this.graph.execute(new GraphLabel(2 * 2, 2 * 2, GraphLabel.Action.DIRECT_ROTATION));
	}

	/**
	 * Binds every tiles to each other
	 * 
	 * @return void
	*/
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

	/**
	 * Implements backtracking algorithm to solve any level.
	 * It also uses memoisation making research lighter in terms of calculus and 
	 * getPossibleMoves() method to search all the moves having an impact on the game.
	 * 
	 * @param currentPath ArrayList<GraphLabel>
	 * @param depth int (maximum recursion depth)
	 * 
	 * @return ArrayList<GraphLabel> (solution, can be null)
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 * 
	 * @see QuadLineGraph#getPossibleMoves()
	*/
	private ArrayList<GraphLabel> backtrack(ArrayList<GraphLabel> currentPath, int depth) {
		if (depth < 0) return null;

		if (this.graph.isValidSolution(currentPath)) return currentPath;

		for (GraphLabel path : this.graph.getPossibleMoves()) {
			currentPath.add(path);

			final ArrayList<GraphLabel> result = this.backtrack(currentPath, depth - 1);
			if (result != null) {
				return result;
			}

			currentPath.remove(currentPath.size() - 1);
		}

		return null;
	}

	/**
	 * Solves any level with backtracking using the above method.
	 * 
	 * @param depth int (maximum recursion depth)
	 * 
	 * @return GraphLabel[] (solution, sometimes empty but never null)
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 * 
	 * @see Level#backtrack() 
	*/
	public GraphLabel[] solve(int depth) {
		if (this.graph.isValid()) return new GraphLabel[0];
		if (depth < 1) return new GraphLabel[0];

		ArrayList<GraphLabel> solution = this.backtrack(new ArrayList<>(), depth);
		return (solution != null) ? solution.toArray(new GraphLabel[0]) : new GraphLabel[0];
	}

	// Displaying methods
	public void displaySolution(GraphLabel[] solution) {
		if (solution.length == 0) {
			System.out.println("NO SOLUTION FOUND.");
			return;
		}

		System.out.println("SOLUTION:");

		for (GraphLabel label : solution) {
			System.out.println("\t- " + label.toString());
		}
	}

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

