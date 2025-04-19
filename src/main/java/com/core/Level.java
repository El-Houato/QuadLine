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
import com.core.tiles.Tile.DirectionType;
import com.model.GameModel;

import java.util.List;
import java.util.Map;
import java.util.Stack;

import javax.swing.Timer;

/**
 * Describes an in game Level (instantiated by the GameModel)
 * 
 * @author Maxence ABRILE
 * @author Mohamed IBRIR
 * @author Marc YOUNAN
 * @author Ouahid HOUAT
 * @author Sarah El MAHBOUB
 * @since 2025-03-22
 */
public class Level implements Observable, Verbose {
	private Tile[][] tiles;
	private QuadLineGraph graph;
	private int levelNumber;
	private Stack<GraphLabel> undo = new Stack<>();
	private Stack<GraphLabel> redo = new Stack<>();

	// Timer properties
	private long elapsedTime;
	private Timer timer;

	private final List<Observer> observers = new ArrayList<>();

	public Level(int n) {
		this.tiles = new Tile[n][n];
		this.graph = new QuadLineGraph(this);
		this.elapsedTime = 0;
		timer = new Timer(1000, e -> updateElapsedTime());
		timer.start();
		this.log("New level created.");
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

	public Stack<GraphLabel> getUndo() {
		return this.undo;
	}
	public void setUndo(Stack<GraphLabel> undo) {
        this.undo = undo;
    }
	public Stack<GraphLabel> getRedo() {
		return this.redo;
	}
	public void setRedo(Stack<GraphLabel> redo) {
        this.redo = redo;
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
	 *           Each node is between two tiles. Tiles have integer coordinates,
	 *           so to avoid node coordinates like (1, 0.5), all values are
	 *           multiplied
	 *           by 2, resulting in (2, 1). After node creation, no further
	 *           calculations
	 *           are needed to link a tile to its nodes.
	 * 
	 *           <strong>WARNING!</strong> DO NOT add, permute, or delete any of the
	 *           nodes
	 *           created below. Performing any of these actions may cause the
	 *           algorithm to
	 *           fail and lead to critical bugs or fatal errors.
	 * 
	 * @author Maxence ABRILE
	 * @author Mohamed IBRIR
	 * @author Marc YOUNAN
	 * @author Ouahid HOUAT
	 * @author Sarah El MAHBOUB
	 * @since 2025-03-22 
 	
	private void addTile(Tile tile, boolean sides [][], int [] types) {
		final int i = tile.getIPos() * 2;
		final int j = tile.getJPos() * 2;

		this.tiles[i / 2][j / 2] = tile;

		QuadLineNode node0 = getOrCreateNode(i - 1, j, sides[0][0], sides[0][1], types[0]);
		QuadLineNode node1 = getOrCreateNode(i, j - 1, sides[1][0], sides[1][1], types[1]);
		QuadLineNode node2 = getOrCreateNode(i + 1, j, sides[2][0], sides[2][1], types[2]);
		QuadLineNode node3 = getOrCreateNode(i, j + 1, sides[3][0], sides[3][1], types[3]);

		this.graph.addNodes(node0, node1, node2, node3);
		tile.addEdges(node0, node1, node2, node3);
	}*/

	private void addTile(Tile tile, boolean[][] sides, int[] types) {
		final int i = tile.getIPos() * 2;
		final int j = tile.getJPos() * 2;
	
		this.tiles[i / 2][j / 2] = tile;
	
		List<int[]> offsets = tile.getNodeOffsets(); 
		List<QuadLineNode> createdNodes = new ArrayList<>();
	
		for (int k = 0; k < offsets.size(); k++) {
			int[] offset = offsets.get(k);
			int ni = i + offset[0];
			int nj = j + offset[1];
	
			boolean isGarage = k < sides.length && sides[k][0];
			boolean isLocked = k < sides.length && sides[k][1];
			int segmentType = k < types.length ? types[k] : 0;
	
			QuadLineNode node = getOrCreateNode(ni, nj, isGarage, isLocked, segmentType);
			createdNodes.add(node);
		}
	
		this.graph.addNodes(createdNodes.toArray(new QuadLineNode[0]));
		tile.addEdges(createdNodes.toArray(new QuadLineNode[0]));
	}

	/* Made by ChatGPT */
	private QuadLineNode getOrCreateNode(int i, int j, boolean isGarage, boolean isLocked, int segmentTypeAccepted) {
		QuadLineNode node = this.graph.getNodeByCoords(i, j);

		if (isGarage && node instanceof QuadLineGarageNode)
			return node;
		if (!isGarage && node != null)
			return node;

		QuadLineNode res = (isGarage ? new QuadLineGarageNode(i, j, isLocked, segmentTypeAccepted) : new QuadLineNode(i, j));

		this.replaceNode(res);
		return res;
	}

	private void replaceNode(QuadLineNode newNode) {
		for (Tile[] tileRow : this.tiles) {
			for (Tile tile : tileRow) {
				if (tile == null)
					continue;

				tile.replaceNode(newNode);
			}
		}

		this.graph.replaceNode(newNode);
	}

	public void createLevel(int levelNumber) {
		JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");
		this.levelNumber = levelNumber;

		loadTiles(reader);
		linkRotationTiles(reader);
		loadSegments(reader);

		this.bindTiles();
	}

	private void loadTiles(JSONFileManager reader) {
		int index = 1;
		while (true) {
			String baseKey = "tile" + index;
			if (reader.read(baseKey + ".i") == null)
				break;

			int i = (int) reader.read(baseKey + ".i");
			int j = (int) reader.read(baseKey + ".j");
			String tileType = (String) reader.read(baseKey + ".tiletype");
			String direction = (String) reader.read(baseKey + ".direction");

			String directionType = (String) reader.read(baseKey + ".directionType");

			if (tileType == null) {
				throw new RuntimeException("Invalid tile data in level file.");
			}

			//Stock the value of "isGarage" wich is the first element and "isLocked" wich is the second element.
			boolean sides [][] = new boolean[4][3];
			int types [] = new int [4];
			
			boolean side1 = checkSideProperty(reader, baseKey, 0, "isGarage");
			boolean side2 = checkSideProperty(reader, baseKey, 1,"isGarage");
			boolean side3 = checkSideProperty(reader, baseKey, 2,"isGarage");
			boolean side4 = checkSideProperty(reader, baseKey, 3,"isGarage");

			boolean locked1 = checkSideProperty(reader, baseKey, 0, "isLocked");
			boolean locked2 = checkSideProperty(reader, baseKey, 1, "isLocked");
			boolean locked3 = checkSideProperty(reader, baseKey, 2, "isLocked");
			boolean locked4 = checkSideProperty(reader, baseKey, 3, "isLocked");

			int type1 = GarageType(reader, baseKey, 0);
			int type2 = GarageType(reader, baseKey, 1);
			int type3 = GarageType(reader, baseKey, 2);
			int type4 = GarageType(reader, baseKey, 3);

			types[0] = type1;
			types[1] = type2;
			types[2] = type3;
			types[3] = type4;

			sides[0][0] = side1; //isGarage
			sides[0][1] = locked1; //isLocked

			sides[1][0] = side2;
			sides[1][1] = locked2;

			sides[2][0] = side3;
			sides[2][1] = locked3;

			sides[3][0] = side4;
			sides[3][1] = locked4;
	
			Tile newTile = createTile(tileType, i, j, direction, directionType);
			if (newTile != null) this.addTile(newTile, sides, types);
	
			index++;
		}
	}

	private boolean checkSideProperty(JSONFileManager reader, String baseKey, int index, String propertyKey) {
		List<Map<String, Object>> sides = (List<Map<String, Object>>) reader.read(baseKey + ".sides");
	
		if (sides != null && index >= 0 && index < sides.size()) {
			Map<String, Object> side = sides.get(index);
	
			if (side != null && side.containsKey(propertyKey)) {
				return (boolean) side.get(propertyKey);
			}
		}
		return false;
	}

	private int GarageType(JSONFileManager reader, String baseKey, int index) {
		List<Map<String, Object>> sides = (List<Map<String, Object>>) reader.read(baseKey + ".sides");
	
		if (sides != null && index >= 0 && index < sides.size()) {
			Map<String, Object> side = sides.get(index);
	
			if (side != null && side.containsKey("type")) {
				return (int) side.get("type");
			}
		}
		return 0;
	}

	private Tile createTile(String tileType, int i, int j, String direction, String directionType) {
		switch (tileType) {
			case "strongtranslation":
				return new StrongTranslationTile(i, j, 4, Direction.fromInt(direction));
			case "rotation":
				return new RotationTile(i, j, 4, DirectionType.fromInt(directionType));
			case "inert":
				return new Tile(i, j, 4);
			case "linked_rotation":
				return new LinkedRotationTile(i, j, 4, null); // Temporairement null
			case "weaktranslation":
				return new WeakTranslationTile(i, j, 4, Direction.fromInt(direction));
			case "chameleon":
				return new ChameleonTile(i, j, 4, Direction.fromInt(direction), DirectionType.DIRECT);
			
			default:
				return null;
		}
	}

	private void linkRotationTiles(JSONFileManager reader) {
		int index = 1;
		while (true) {
			String baseKey = "tile" + index;
			if (reader.read(baseKey + ".i") == null)
				break;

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
			if (reader.read(baseKey + ".x") == null)
				break;

			int segmentX = (int) reader.read(baseKey + ".x");
			int segmentY = (int) reader.read(baseKey + ".y");
			int segmenttype = (int) reader.read(baseKey + ".segmenttype");

			this.placeSegment(segmentX, segmentY, segmenttype);
			index++;
		}
	}

	private void placeSegment(int x, int y, int segmenttype) {
		Node targetNode = this.graph.getNodeByCoords(x, y);
		System.out.println("placeSegment");
		System.out.println("targeted node : " + targetNode + " "+ x + " " + y);
		if (targetNode != null) {
			targetNode.setContent(new Segment(SegmentType.fromValue(segmenttype), false)); // On place le segment
		} else {
			throw new RuntimeException("No node found at (" + x + ", " + y + ")");
		}
	}

	/**
	 * Executes level
	 * 
	 * @return void
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void execute(int y, int x) {
		this.tiles[y][x].execute(this.graph);
		if (graph.isLevelSolved()) {
			this.stopTimer();
			notifyObservers(this, null, "GAME_FINISHED");
		}

        this.log("\n");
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
	 * getPossibleMoves() method to search all the moves having an impact on the
	 * game.
	 * 
	 * @param currentPath ArrayList<GraphLabel>
	 * @param depth       int (maximum recursion depth)
	 * 
	 * @return ArrayList<GraphLabel> (solution, can be null)
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 * 
	 * @see QuadLineGraph#getPossibleMoves()
	 */
	private ArrayList<GraphLabel> backtrack(ArrayList<GraphLabel> currentPath, int depth) {
		if (depth < 0)
			return null;

		if (this.graph.isValidSolution(currentPath))
			return currentPath;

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
		if (this.graph.isValid())
			return new GraphLabel[0];
		if (depth < 1)
			return new GraphLabel[0];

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

	private void updateElapsedTime() {
		this.elapsedTime++;
		notifyObservers(this, getFormattedElapsedTime(), "TIME_UPDATED");
	}

	public void stopTimer() {
		this.timer.stop();
	}

	public String getFormattedElapsedTime() {
		long minutes = this.elapsedTime / 60;
		long seconds = this.elapsedTime % 60;
		String min = "";
		String sec = "";
		if (minutes < 10) {
			min += "0" + minutes;
		} else {
			min += minutes;
		}
		if (seconds < 10) {
			sec += "0" + seconds;
		} else {
			sec += seconds;
		}
    	return min + " : " + sec;
	}

	public void undoAction() {
		System.out.println("on est dans le undoAction");
		if (!undo.isEmpty()) {
			GraphLabel lastAction = this.undo.pop();
			this.graph.execute(lastAction.getReversedAction());
			this.redo.push(lastAction);
		}
	}
	
	public void redoAction() {
		if (!redo.isEmpty()) {
			GraphLabel lastAction = this.redo.pop();
			lastAction.setIsRedoneAction(true);
			this.graph.execute(lastAction);
			this.undo.push(lastAction);
			
		}
	}

	public void registerAction(GraphLabel label) {
        undo.push(label);
        redo.clear();
    }

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

	public void createTriangleLevel() {
		this.levelNumber = -1; 
	
		int rows = 6;
		int cols = 6;
		this.tiles = new Tile[rows][cols];
	
		// === Triangle 1 : pointe vers le haut ===
		int i1 = 2, j1 = 2;
		TriangleTile triangle1 = new TriangleTile(i1, j1, TriangleTile.Orientation.UP);
	
		boolean[][] sides1 = new boolean[3][2]; 
		int[] types1 = new int[3];             
	
		// Tous les côtés simples sans garage
		sides1[0][0] = false; sides1[0][1] = false; types1[0] = 0;
		sides1[1][0] = false; sides1[1][1] = false; types1[1] = 0;
		sides1[2][0] = false; sides1[2][1] = false; types1[2] = 0;
	
		this.addTile(triangle1, sides1, types1);
	
		// === Triangle 2 : pointe vers le bas ===
		int i2 = 3, j2 = 2;
		TriangleTile triangle2 = new TriangleTile(i2, j2, TriangleTile.Orientation.DOWN);
	
		boolean[][] sides2 = new boolean[3][2];
		int[] types2 = new int[3];
	
		sides2[0][0] = false; sides2[0][1] = false; types2[0] = 0;
		sides2[1][0] = false; sides2[1][1] = false; types2[1] = 0;
		sides2[2][0] = false; sides2[2][1] = false; types2[2] = 0;
	
		this.addTile(triangle2, sides2, types2);
	
		// === Lier tous les tiles au graphe ===
		this.bindTiles();
	
		// === Placer un segment pour test ===
		// ATTENTION : les coordonnées des nodes sont doublées => (2,2) * 2 = (4,4), etc.
		int startX = 4;
		int startY = 3;
		int segmentType = 0;
	
		this.placeSegment(startX, startY, segmentType);
	}

	/**
 * Execute une tuile triangle à la position (i, j)
 * et vérifie si le niveau triangle est résolu.
 *
 * @author Marc
 */
	public void executeTriangleLevel(int i, int j) {
		if (this.tiles[i][j] == null) {
			System.out.println("Aucune tuile à cette position !");
			return;
		}

		this.tiles[i][j].execute(this.graph);

		if (graph.isLevelSolved()) {
			this.stopTimer();
			System.out.println("✅ Niveau triangle terminé !");
		} else {
			System.out.println("▶️ Exécution terminée pour (" + i + ", " + j + ")");
		}

		this.log("\n");
	}

}
