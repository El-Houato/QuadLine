package com.core;

import com.util.Observable;
import com.util.Observer;
import com.util.json.JSONFileManager;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;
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
import javax.swing.Timer;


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

	// Timer properties
	private long elapsedTime;
	private Timer timer;
	
	private final List<Observer> observers = new ArrayList<>();

	public Level(int n) {
		this.tiles = new Tile[n][n];
		this.graph = new QuadLineGraph();
		this.undoRedo = new UndoRedoModel(this.graph);
		this.elapsedTime = 0;
		timer = new Timer(1000, e -> updateElapsedTime()); 
        timer.start();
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
	 * @author Mohammed IBRIR
	 * @author Marc YOUNAN
	 * @author Ouahid HOUAT
	 * @author Sarah El MAHBOUB
	 * @since 2025-03-22 
 	*/
	private void addTile(Tile tile, boolean sides [][]) {
		final int i = tile.getIPos() * 2;
		final int j = tile.getJPos() * 2;

		this.tiles[i / 2][j / 2] = tile;

		QuadLineNode node0 = getOrCreateNode(i - 1, j, sides[0][0], sides[0][1],0);
		QuadLineNode node1 = getOrCreateNode(i, j - 1, sides[1][0], sides[1][1],0);
		QuadLineNode node2 = getOrCreateNode(i + 1, j, sides[2][0], sides[2][1],0);
		QuadLineNode node3 = getOrCreateNode(i, j + 1, sides[3][0], sides[3][1],0);

		this.graph.addNodes(node0, node1, node2, node3);
		tile.addEdges(node0, node1, node2, node3);
	}

	/* Made by ChatGPT */
	private QuadLineNode getOrCreateNode(int i, int j, boolean isGarage, boolean isLocked, int segmentTypeAccepted) {
		QuadLineNode node = this.graph.getNodeByCoords(i, j);

		if (isGarage && node instanceof QuadLineGarageNode) return node;
		if (!isGarage && node != null) return node;

		QuadLineNode res = (isGarage ? new QuadLineGarageNode(i, j, isLocked, segmentTypeAccepted) : new QuadLineNode(i, j));

		this.replaceNode(res);
		return res;
	}

	private void replaceNode(QuadLineNode newNode) {
		for (Tile[] tileRow : this.tiles) {
			for (Tile tile : tileRow) {
				if (tile == null) continue;
				
				tile.replaceNode(newNode);
			}
		}

		this.graph.replaceNode(newNode);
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
			if (reader.read(baseKey + ".i") == null)
				break;

			int i = (int) reader.read(baseKey + ".i");
			int j = (int) reader.read(baseKey + ".j");
			String tileType = (String) reader.read(baseKey + ".tiletype");
			String direction = (String) reader.read(baseKey + ".direction");

			if (tileType == null || direction == null) {
				throw new RuntimeException("Invalid tile data in level file.");
			}

			//Stock the value of "isGarage" wich is the first element and "isLocked" wich is the second element.
			boolean sides [][] = new boolean[4][2]; 
			
			boolean side1 = isGarage(reader, baseKey, 0);
			boolean side2 = isGarage(reader, baseKey, 1);
			boolean side3 = isGarage(reader, baseKey, 2);
			boolean side4 = isGarage(reader, baseKey, 3);

			boolean locked1 = isLocked(reader, baseKey, 0);
			boolean locked2 = isLocked(reader, baseKey, 1);
			boolean locked3 = isLocked(reader, baseKey, 2);
			boolean locked4 = isLocked(reader, baseKey, 3);

			sides[0][0] = side1; //isGarage
			sides[0][1] = locked1; //isLocked

			sides[1][0] = side2;
			sides[1][1] = locked2;

			sides[2][0] = side3;
			sides[2][1] = locked3;

			sides[3][0] = side4;
			sides[3][1] = locked4;
	
			Tile newTile = createTile(tileType, i, j, direction);
			if (newTile != null) this.addTile(newTile, sides);
	
			index++;
		}
	}

	private boolean isGarage(JSONFileManager reader, String baseKey, int index) {

		List<Map<String, Object>> sides = (List<Map<String, Object>>) reader.read(baseKey + ".sides");

		if (sides != null && index >= 0 && index < sides.size()) {

			Map<String, Object> side = sides.get(index);
			
			if (side != null && side.containsKey("isGarage")) {

				boolean isGarage = (boolean) side.get("isGarage");
				return isGarage;
			}
		}
		return false;
	}

	private boolean isLocked(JSONFileManager reader, String baseKey, int index) {

		List<Map<String, Object>> sides = (List<Map<String, Object>>) reader.read(baseKey + ".sides");

		if (sides != null && index >= 0 && index < sides.size()) {

			Map<String, Object> side = sides.get(index);
			
			if (side != null && side.containsKey("isLocked")) {

				boolean isLocked = (boolean) side.get("isLocked");
				return isLocked;
			}
		}
		return false;
	}

	private Tile createTile(String tileType, int i, int j, String direction) {
		switch (tileType) {
			case "strongtranslation":
				return new StrongTranslationTile(i, j, 4, Direction.fromInt(direction));
			case "rotation":
				return new RotationTile(i, j, 4);
			case "inert":
				return new Tile(i, j, 4);
			case "linked_rotation":
				return new LinkedRotationTile(i, j, 4, null); // Temporairement null
			case "weaktranslation":
				return new WeakTranslationTile(i, j, 4, Direction.fromInt(direction));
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
	public void execute(int y, int x, UndoRedoModel u) {
		if (u == null) {
			System.err.println("UndoRedo Model is null");
		}

		this.tiles[y][x].execute(this.graph, u);
		
		if (graph.isLevelSolved()) {
			this.stopTimer();
            notifyObservers(this, null, "GAME_FINISHED"); 
        }

        this.log("\n");
		// this.display();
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
		}
		else {
			min += minutes;
		}
		if (seconds < 10) {
			sec += "0" + seconds;
		}
		else {
			sec += seconds;
		}
    	return min + " : " + sec;
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

}
