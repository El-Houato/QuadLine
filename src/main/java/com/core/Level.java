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
import java.util.Map;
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
	 private void addTile(Tile tile, boolean side1, boolean side2, boolean side3, boolean side4) {
		// On multiplie par 2 pour avoir des coordonnées d'entiers pour manipuler les nœuds dans le graphe
		final int i = tile.getIPos() * 2;
		final int j = tile.getJPos() * 2;
	
		// Ajouter le tile à la matrice de tiles
		this.tiles[i / 2][j / 2] = tile;
	
		// Ajouter des arêtes au graphe
		// Pour éviter des erreurs, on ne doit pas inverser les coordonnées (i, j) -> (j, i)
	
		QuadLineNode node0;
		QuadLineNode node1;
		QuadLineNode node2;
		QuadLineNode node3;

		if (side1) {
			node0 = Optional.ofNullable((QuadLineGarageNode) this.graph.getNodeByCoords(i - 1, j))
				.orElseGet(() -> new QuadLineGarageNode(i - 1, j));
		} else {
			node0 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i - 1, j))
				.orElseGet(() -> new QuadLineNode(i - 1, j));
		}

		if (side2) {
			node1 = Optional.ofNullable((QuadLineGarageNode) this.graph.getNodeByCoords(i, j - 1))
				.orElseGet(() -> new QuadLineGarageNode(i, j - 1));
		} else {
			node1 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i, j - 1))
				.orElseGet(() -> new QuadLineNode(i, j - 1));
		}

		if (side3) {
			node2 = Optional.ofNullable((QuadLineGarageNode) this.graph.getNodeByCoords(i + 1, j))
				.orElseGet(() -> new QuadLineGarageNode(i + 1, j));
		} else {
			node2 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i + 1, j))
				.orElseGet(() -> new QuadLineNode(i + 1, j));
		}

		if (side4) {
			node3 = Optional.ofNullable((QuadLineGarageNode) this.graph.getNodeByCoords(i, j + 1))
				.orElseGet(() -> new QuadLineGarageNode(i, j + 1));
		} else {
			node3 = Optional.ofNullable((QuadLineNode) this.graph.getNodeByCoords(i, j + 1))
				.orElseGet(() -> new QuadLineNode(i, j + 1));
		}

		this.graph.addNodes(node0, node1, node2, node3);
		tile.addEdges(node0, node1, node2, node3);
	}
	
	

	public void createLevel(int levelNumber) {
		JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");
	
		loadTiles(reader);
		linkRotationTiles(reader);
		loadSegments(reader);
	
		this.bindTiles();
	}

	private void loadTiles(JSONFileManager reader) {
		int index = 1;
		while (true) {
			String baseKey = "tile" + index;
			if (reader.read(baseKey + ".i") == null) break;
	
			int i = (int) reader.read(baseKey + ".i");
			int j = (int) reader.read(baseKey + ".j");
			String tileType = (String) reader.read(baseKey + ".tiletype");
			String direction = (String) reader.read(baseKey + ".direction");
	
			if (tileType == null || direction == null) {
				throw new RuntimeException("Invalid tile data in level file.");
			}
			
			System.out.println("Tiles" + index);
			boolean side1 = loadNode(reader, baseKey, 0);
			boolean side2 = loadNode(reader, baseKey, 1);
			boolean side3 = loadNode(reader, baseKey, 2);
			boolean side4 = loadNode(reader, baseKey, 3);
	
			Tile newTile = createTile(tileType, i, j, direction);
			if (newTile != null) this.addTile(newTile, side1, side2, side3, side4);
	
			index++;
		}
	}

	private boolean loadNode(JSONFileManager reader, String baseKey, int index) {
		// Lire directement le tableau complet 'sides' du JSON
		List<Map<String, Object>> sides = (List<Map<String, Object>>) reader.read(baseKey + ".sides");
		
		// Vérifier que la liste 'sides' est valide et que l'index est dans les limites
		if (sides != null && index >= 0 && index < sides.size()) {
			// Récupérer l'objet à l'index spécifique
			Map<String, Object> side = sides.get(index);
			
			if (side != null && side.containsKey("isGarage")) {
				// Accéder à la valeur 'isGarage'
				boolean isGarage = (boolean) side.get("isGarage");
				System.out.println("Side " + index + " isGarage: " + isGarage);
				return isGarage;
			}
		}
		System.out.println("False");
		return false;
	}

	private Tile createTile(String tileType, int i, int j, String direction) {
		switch (tileType) {
			case "translation":
				return new TranslationTile(i, j, 4, Direction.fromInt(direction));
			case "rotation":
				return new RotationTile(i, j, 4);
			case "inert":
				return new Tile(i, j, 4);
			case "linked_rotation":
				return new LinkedRotationTile(i, j, 4, null); // Temporairement null
			default:
				return null;
		}
	}

	private void linkRotationTiles(JSONFileManager reader) {
		int index = 1;
		while (true) {
			String baseKey = "tile" + index;
			if (reader.read(baseKey + ".i") == null) break;
	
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
	}

	private void loadSegments(JSONFileManager reader) {
		int index = 1;
		while (true) {
			String baseKey = "Segment" + index;
			if (reader.read(baseKey + ".x") == null) break;

			int segmentX = (int) reader.read(baseKey + ".x");
			int segmentY = (int) reader.read(baseKey + ".y");

			this.placeSegment(segmentX, segmentY);
			index++;
		}

		QuadLineGarageNode garage = new QuadLineGarageNode(3, 6);
		this.graph.replaceNode(garage);

		System.out.println("SUPPOSED GARAGE NODE: " + this.graph.getNodeByCoords(3, 6));

		this.bindTiles();

		this.display();
	}

	private void placeSegment(int x, int y) {
		Node targetNode = this.graph.getNodeByCoords(x, y);

		if (targetNode != null) {
			targetNode.setContent(new Segment(SegmentType.THREE, false)); // On place le segment
		} else {
			throw new RuntimeException("No node found at (" + x + ", " + y + ")");
		}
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
		if (u == null) {
			System.err.println("UndoRedo Model is null");
		}
		this.tiles[y][x].execute(this.graph, u);
		if (graph.isLevelSolved()) {
            notifyObservers(this, null, "GAME_FINISHED"); 
        }

        System.out.println("\n\n\n\n");
		this.display();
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
