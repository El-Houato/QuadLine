package com.core;

import com.util.Observable;
import com.util.Observer;
import com.util.json.JSONFileManager;
import com.util.Verbose;

import com.core.segments.*;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;

import com.util.graph.*;
import com.core.graph.*;
import com.core.tiles.*;
import com.core.tiles.Tile.Direction;
import com.core.tiles.Tile.DirectionType;
import com.core.tiles.TriangleTile.Orientation;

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
	private final Deque<LevelState> undo = new ArrayDeque<>();
	private final Deque<LevelState> redo = new ArrayDeque<>();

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

	// public Deque<LevelState> getUndo() {
	// 	return this.undo;
	// }

	// public Deque<LevelState> getRedo() {
	// 	return this.redo;
	// }

	// public void emptyUndo() {
	// 	this.undo.clear();
	// }

	// public void emptyRedo() {
	// 	this.redo.clear();
	// }

	// Setters
	public void setTile(Tile tile, int i, int j) {
		this.tiles[i][j] = tile;
	}

	// public void setRedo(Stack<GraphLabel> redo) {
	// 	this.redo = redo;
	// }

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
	 *           Each node is positioned relative to the center of the tile, and
	 *           since tiles use integer
	 *           coordinates, node positions are scaled by 2 to avoid fractional
	 *           values.
	 *           This ensures all node coordinates remain integers (e.g., tile (1,
	 *           0) leads to node (2, 0)).
	 *           <p>
	 *           The tile provides its node layout via {@code getNodeOffsets()},
	 *           specifying the relative
	 *           positions of the nodes it connects to. For each offset, this method
	 *           creates or retrieves
	 *           the corresponding {@code QuadLineNode}, and configures it based on
	 *           the optional
	 *           {@code sides} and {@code types} arrays:
	 *           <ul>
	 *           <li>{@code sides[k][0]} → whether the node is a garage</li>
	 *           <li>{@code sides[k][1]} → whether the node is locked</li>
	 *           <li>{@code types[k]} → the segment type to initialize at the node
	 *           (if any)</li>
	 *           </ul>
	 *           These arrays must follow the same order and length as the node
	 *           offsets defined by the tile.
	 *           <p>
	 *           <strong>WARNING:</strong> Do not add, remove, or reorder nodes
	 *           arbitrarily.
	 *           The node list must remain consistent to preserve graph integrity.
	 *
	 * @param tile  The tile to be added to the grid.
	 * @param sides Per-node flags: [isGarage, isLocked].
	 * @param types Segment types for each node.
	 * 
	 * 
	 * @author Marc YOUNAN
	 * @author Ouahid HOUAT
	 * @author Sarah El MAHBOUB
	 * @since 2025-05-03
 	*/
	public void addTile(Tile tile, boolean sides[][], int[] types) {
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
		System.out.println("Checking node at (" + i + ", " + j + ")");
		QuadLineNode node = this.graph.getNodeByCoords(i, j);
		if (node != null) {
			System.out.println("Found existing node!");
		} else {
			System.out.println("No node found, creating new one.");
		}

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
		this.levelNumber = levelNumber;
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
			String orientation = (String) reader.read(baseKey + ".orientation");
			String directionType = (String) reader.read(baseKey + ".directionType");

			if (tileType == null) {
				throw new RuntimeException("Invalid tile data in level file.");
			}
			int nbSides = tileType.equals("triangle") ? 3 : 4; // TODO : a readapter pour les hexagonales
			// Stock the value of "isGarage" wich is the first element and "isLocked" wich
			// is the second element.
			boolean sides[][] = new boolean[nbSides][3];
			int types[] = new int[nbSides];

			for (int k = 0; k < nbSides; k++) {
				boolean isGarage = checkSideProperty(reader, baseKey, k, "isGarage");
				boolean isLocked = checkSideProperty(reader, baseKey, k, "isLocked");
				int type = GarageType(reader, baseKey, k);

				sides[k][0] = isGarage;
				sides[k][1] = isLocked;
				types[k] = type;
			}

			Tile newTile = createTile(tileType, i, j, direction, directionType, orientation);

			if (reader.read(baseKey + ".fragile") != null) {
				int usesLeft = (int) reader.read(baseKey + ".fragile.usesLeft");
				newTile = new FragileTile(newTile, usesLeft);
			}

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

	private Tile createTile(String tileType, int i, int j, String direction, String directionType, String orientation) {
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
			case "triangle":
				if (orientation != null) return new TriangleTile(i, j, Orientation.fromInt(orientation));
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
		QuadLineNode targetNode = this.graph.getNodeByCoords(x, y);
		System.out.println("placeSegment");
		System.out.println("targeted node : " + targetNode + " " + x + " " + y);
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
			notifyObservers(this, null, "GAME_WON");
		}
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
		if (!undo.isEmpty()) {
			LevelState previousState = undo.pop();
			redo.push(new LevelState(this.graph.getNodes(), this.tiles));
			previousState.applyTo(this.graph.getNodes(), this.tiles);
		}
	}

	public void redoAction() {
		if (!redo.isEmpty()) {
			LevelState nextState = redo.pop();
			undo.push(new LevelState(this.graph.getNodes(), this.tiles));
			nextState.applyTo(this.graph.getNodes(), this.tiles);

		}
	}

	public void saveState() {
		List<QuadLineNode> copiedNodes = new ArrayList<>();

		for (QuadLineNode node : graph.getNodes()) {
			if (node instanceof QuadLineGarageNode) {
				copiedNodes.add(((QuadLineGarageNode) node).deepCopy());
			} else if (node instanceof QuadLineTeleportationNode) {
				copiedNodes.add(((QuadLineTeleportationNode) node).deepCopy());
			} else {
				copiedNodes.add(node.deepCopy());
			}
		}

		undo.push(new LevelState(copiedNodes, this.tiles));
		redo.clear();
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

	public void resetLevel() {
		this.tiles = new Tile[getSize()][getSize()];
		this.graph = new QuadLineGraph(this);
		// this.undo.clear();
		// this.redo.clear();
		this.elapsedTime = 0;
		this.timer.restart();
		createLevel(this.levelNumber);
		notifyObservers(this, null, "LEVEL_RESET");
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
