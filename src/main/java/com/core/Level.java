package com.core;

import com.util.Observable;
import com.util.Observer;
import com.util.json.JSONFileManager;
import com.util.Verbose;

import com.core.segments.*;

import java.util.ArrayList;
import java.util.HashMap;

import com.util.graph.*;
import com.core.graph.*;
import com.core.tiles.*;
import com.core.tiles.Tile.Direction;
import com.core.tiles.Tile.DirectionType;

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
		// this.log("New level created.");
	}

	// Getters
	public QuadLineGraph getGraph() {
		return this.graph;
	}

	public Tile[][] getTiles() {
		return this.tiles;
	}

	public int getSize() {
		return this.tiles.length;
	}

	public Tile getTile(int i, int j) {
		return this.tiles[i][j];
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

	// Setters
	public void setTile(Tile tile, int i, int j) {
		this.tiles[i][j] = tile;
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
 	*/
	public void addTile(Tile tile, boolean sides[][], int[] types) {
		final int i = tile.getIPos() * 2;
		final int j = tile.getJPos() * 2;

		this.tiles[i / 2][j / 2] = tile;

		QuadLineNode node0 = getOrCreateNode(i - 1, j, sides[0][0], sides[0][1], types[0]);
		QuadLineNode node1 = getOrCreateNode(i, j - 1, sides[1][0], sides[1][1], types[1]);
		QuadLineNode node2 = getOrCreateNode(i + 1, j, sides[2][0], sides[2][1], types[2]);
		QuadLineNode node3 = getOrCreateNode(i, j + 1, sides[3][0], sides[3][1], types[3]);

		this.graph.addNodes(node0, node1, node2, node3);
		tile.addEdges(node0, node1, node2, node3);
	}

	/* Made by ChatGPT */
	private QuadLineNode getOrCreateNode(int i, int j, boolean isGarage, boolean isLocked, int segmentTypeAccepted) {
		QuadLineNode node = this.graph.getNodeByCoords(i, j);

		if (isGarage && node instanceof QuadLineGarageNode)
			return node;
		if (!isGarage && node != null)
			return node;

		QuadLineNode res = (isGarage ? new QuadLineGarageNode(i, j, isLocked, segmentTypeAccepted)
				: new QuadLineNode(i, j));

		this.replaceNode(res);
		return res;
	}

	public void replaceNode(QuadLineNode newNode) {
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

			// Stock the value of "isGarage" wich is the first element and "isLocked" wich
			// is the second element.
			boolean sides[][] = new boolean[4][3];
			int types[] = new int[4];

			boolean side1 = checkSideProperty(reader, baseKey, 0, "isGarage");
			boolean side2 = checkSideProperty(reader, baseKey, 1, "isGarage");
			boolean side3 = checkSideProperty(reader, baseKey, 2, "isGarage");
			boolean side4 = checkSideProperty(reader, baseKey, 3, "isGarage");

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

			sides[0][0] = side1; // isGarage
			sides[0][1] = locked1; // isLocked

			sides[1][0] = side2;
			sides[1][1] = locked2;

			sides[2][0] = side3;
			sides[2][1] = locked3;

			sides[3][0] = side4;
			sides[3][1] = locked4;

			Tile newTile = createTile(tileType, i, j, direction, directionType);
			if (newTile != null)
				this.addTile(newTile, sides, types);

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
				return new ChameleonTile(i, j, 4, Direction.fromInt(direction), DirectionType.fromInt(directionType));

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
		System.out.println("targeted node : " + targetNode + " " + x + " " + y);
		if (targetNode != null) {
			targetNode.setContent(new Segment(SegmentType.fromValue(segmenttype), false)); // On place le segment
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
		this.graph.execute(new GraphLabel(2 * 2, 2 * 2, GraphLabel.Action.DIRECT_CLOCKWISE_ROTATION));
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
		// this.log("\n");
	}

	/**
	 * Binds every tiles to each other
	 * 
	 * @return void
	 */
	private void bindTiles() {
		// this.log("Binding tiles.");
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
		// this.log("Displaying current level in console :");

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

	public void reloadLevel() {
		// Clear the graph and tiles
		this.graph.clear();
		this.tiles = new Tile[getSize()][getSize()];

		// Reload the level
		JSONFileManager reader = new JSONFileManager("assets/level/level" + levelNumber + ".json");

		loadTiles(reader);
		linkRotationTiles(reader);
		loadSegments(reader);

		this.bindTiles();
	}

	public void save(String fileName, Tile[][] tiles) {
		JSONFileManager manager = new JSONFileManager("assets/levelfromeditor/" + fileName + ".json");

		manager.create();
		int tileindex = 1;
		for (int i = 0; i < tiles.length; i++) {
			for (int j = 0; j < tiles[i].length; j++) {
				Tile tile = tiles[i][j];
				if (tile == null) continue;

				Map<String, Object> tileData = new HashMap<>();
				tileData.put("i", i);
				tileData.put("j", j);

				if (tile instanceof RotationTile) {
					tileData.put("tiletype", "rotation");	
					tileData.put("directionType", ((RotationTile) tile).getDirectionTypeString());
				}
				else if (tile instanceof WeakTranslationTile) {
					tileData.put("tiletype", "weaktranslation");
					tileData.put("direction", ((WeakTranslationTile) tile).getDirection().toString());
				}
				else if (tile instanceof StrongTranslationTile) {
					tileData.put("tiletype", "strongtranslation");
					tileData.put("direction", ((StrongTranslationTile) tile).getDirection().toString());
				}

				List<Map<String, Object>> sides = new ArrayList<>();
				QuadLineNode[] edges = tile.getEdges();
				for (QuadLineNode edge : edges) {
					if(edge == null) continue;
					Map<String, Object> sideData = new HashMap<>();
					if (edge instanceof QuadLineGarageNode) {
						QuadLineGarageNode garageNode = (QuadLineGarageNode) edge;
						sideData.put("isGarage", true);
						sideData.put("isLocked", garageNode.getIsLocked());
						if(garageNode.getSegmentTypeAccepted() == SegmentType.ZERO) {
							sideData.put("type", 0);
						} else if(garageNode.getSegmentTypeAccepted() == SegmentType.ONE) {
							sideData.put("type", 1);
						} else if(garageNode.getSegmentTypeAccepted() == SegmentType.TWO) {
							sideData.put("type", 2);
						} else if(garageNode.getSegmentTypeAccepted() == SegmentType.THREE) {
							sideData.put("type", 3);
						} else if(garageNode.getSegmentTypeAccepted() == SegmentType.KEY) {
							sideData.put("type", 4);
						}
					} else {
						sideData.put("isGarage", false);
						sideData.put("isLocked", false);
						sideData.put("type", 0);
					}
					sides.add(sideData);
				}
				tileData.put("sides", sides);

				manager.writeLine("tile" + tileindex, tileData);
				tileindex++;
			}
		}
		int segmentIndex = 1;
		for (int i = 0; i < tiles.length; i++) {
			for (int j = 0; j < tiles[i].length; j++) {
				Tile tile = tiles[i][j];
				if (tile == null) continue;
				QuadLineNode[] edges = tile.getEdges();
				for (QuadLineNode edge : edges) {
					if (edge == null) continue;
					if (edge.getCurrentContent() != null) {
						Segment segment = (Segment) edge.getCurrentContent();
						Map<String, Object> segmentData = new HashMap<>();
						segmentData.put("x", edge.getIPos());
						segmentData.put("y", edge.getJPos());
						segmentData.put("segmenttype", segment.getValue());
						segmentData.put("isHeavy", segment.isHeavy());
						manager.writeLine("Segment" + segmentIndex++, segmentData);
					}
				}
			}
		}
	}
}
