package com.core;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.Timer;

import com.core.graph.QuadLineGarageNode;
import com.core.graph.QuadLineGraph;
import com.core.graph.QuadLineNode;
import com.core.graph.QuadLineTeleportationNode;
import com.core.segments.Segment;
import com.core.segments.SegmentType;
import com.core.tiles.ChameleonTile;
import com.core.tiles.FragileTile;
import com.core.tiles.LinkedRotationTile;
import com.core.tiles.RotationTile;
import com.core.tiles.StrongTranslationTile;
import com.core.tiles.Tile;
import com.core.tiles.Tile.Direction;
import com.core.tiles.Tile.DirectionType;
import com.core.tiles.TriangleTile;
import com.core.tiles.TriangleTile.Orientation;
import com.core.tiles.WeakTranslationTile;
import com.util.Observable;
import com.util.Observer;
import com.util.Verbose;
import com.util.graph.GraphLabel;
import com.util.json.JSONFileManager;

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
	private String levelName;
	private final Deque<LevelState> undo = new ArrayDeque<>();
	private final Deque<LevelState> redo = new ArrayDeque<>();

	private int[] hintTile;

	private boolean isBacktrackingRunning = false;
	private boolean isEditorLevel = false;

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

	public int[] getHintTile() {
		return this.hintTile;
	}

	// public Deque<LevelState> getUndo() {
	// return this.undo;
	// }

	// public Deque<LevelState> getRedo() {
	// return this.redo;
	// }

	// public void emptyUndo() {
	// this.undo.clear();
	// }

	// public void emptyRedo() {
	// this.redo.clear();
	// }

	// Setters
	public void setTile(Tile tile, int i, int j) {
		this.tiles[i][j] = tile;
	}

	public void setHintTile(int[] hintTile) {
		this.hintTile = hintTile;
	}

	// public void setRedo(Stack<GraphLabel> redo) {
	// this.redo = redo;
	// }

	public String getLevelName() {
		return this.levelName;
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
	 * @author Mohamed IBRIR
	 * @author Maxence ABRILE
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

	/**
	 * Loads and initializes the level from the JSON file corresponding to the given
	 * level name.
	 * <p>
	 * This method sets the current level name, creates a JSONFileManager for the
	 * level file,
	 * and sequentially loads all tiles, links rotation tiles, and loads segments as
	 * defined in the file.
	 * After loading, it binds all tiles to the graph structure.
	 * </p>
	 *
	 * @param name The number of the level to load (corresponds to "assets/level/" +
	 *             name).
	 */
	public void createLevel(String name) {
		this.levelName = name;
		this.isEditorLevel = false;
		JSONFileManager reader = new JSONFileManager("assets/level/" + name);

		loadTiles(reader);
		linkRotationTiles(reader);
		loadSegments(reader);

		this.bindTiles();
	}

	/**
	 * Loads and initializes the level edited from the JSON file corresponding to
	 * the given level name.
	 * <p>
	 * This method sets the current level name, creates a JSONFileManager for the
	 * level file,
	 * and sequentially loads all tiles, links rotation tiles, and loads segments as
	 * defined in the file.
	 * After loading, it binds all tiles to the graph structure.
	 * </p>
	 *
	 * @param name The number of the level to load (corresponds to "assets/level/" +
	 *             name).
	 */
	public void createLevelEditor(String name) {
		this.levelName = name;
		this.isEditorLevel = true;
		JSONFileManager reader = new JSONFileManager("assets/levelfromeditor/" + name);

		loadTiles(reader);
		linkRotationTiles(reader);
		loadSegments(reader);

		this.bindTiles();
	}

	/**
	 * Loads all tiles from the JSON file using the provided JSONFileManager.
	 * For each tile entry, reads its properties (position, type, direction,
	 * orientation, etc.),
	 * constructs the corresponding Tile object, and adds it to the grid.
	 * Handles fragile tiles and per-side properties (garage, locked, type).
	 * 
	 * @param reader The JSONFileManager to read tile data from.
	 * @throws RuntimeException if a tile entry is invalid or missing required data.
	 */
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
			int nbSides = tileType.equals("triangle") ? 3 : 4;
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

	/**
	 * Checks if a specific property is set for a given side of a tile in the JSON
	 * file.
	 * <p>
	 * Reads the "sides" array for the tile, retrieves the side at the given index,
	 * and returns the boolean value of the specified property key (e.g.,
	 * "isGarage", "isLocked").
	 * Returns false if the side or property is not present.
	 *
	 * @param reader      The JSONFileManager to read from.
	 * @param baseKey     The base key for the tile (e.g., "tile1").
	 * @param index       The index of the side to check.
	 * @param propertyKey The property key to look for (e.g., "isGarage").
	 * @return true if the property is set to true for the side, false otherwise.
	 */
	private boolean checkSideProperty(JSONFileManager reader, String baseKey, int index, String propertyKey) {
		Object sidesObj = reader.read(baseKey + ".sides");
		List<Map<String, Object>> sides = null;
		if (sidesObj instanceof List<?>) {
			sides = new ArrayList<>();
			for (Object item : (List<?>) sidesObj) {
				if (item instanceof Map<?, ?>) {
					@SuppressWarnings("unchecked")
					Map<String, Object> side = (Map<String, Object>) item;
					sides.add(side);
				}
			}
		}

		if (sides != null && index >= 0 && index < sides.size()) {
			Map<String, Object> side = sides.get(index);

			if (side != null && side.containsKey(propertyKey)) {
				return (boolean) side.get(propertyKey);
			}
		}
		return false;
	}

	/**
	 * Retrieves the segment type accepted by a garage for a given side of a tile
	 * from the JSON file.
	 * <p>
	 * Reads the "sides" array for the tile, retrieves the side at the given index,
	 * and returns the integer value of the "type" property if present.
	 * Returns 0 if the side or property is not present.
	 *
	 * @param reader  The JSONFileManager to read from.
	 * @param baseKey The base key for the tile (e.g., "tile1").
	 * @param index   The index of the side to check.
	 * @return The segment type as an integer, or 0 if not specified.
	 */
	private int GarageType(JSONFileManager reader, String baseKey, int index) {
		Object sidesObj = reader.read(baseKey + ".sides");
		List<Map<String, Object>> sides = null;
		if (sidesObj instanceof List<?>) {
			sides = new ArrayList<>();
			for (Object item : (List<?>) sidesObj) {
				if (item instanceof Map<?, ?>) {
					@SuppressWarnings("unchecked")
					Map<String, Object> side = (Map<String, Object>) item;
					sides.add(side);
				}
			}
		}

		if (sides != null && index >= 0 && index < sides.size()) {
			Map<String, Object> side = sides.get(index);

			if (side != null && side.containsKey("type")) {
				return (int) side.get("type");
			}
		}
		return 0;
	}

	/**
	 * Creates a Tile object of the appropriate subclass based on the tile type and
	 * properties.
	 * <p>
	 * Instantiates the correct Tile subclass (e.g., StrongTranslationTile,
	 * RotationTile, etc.)
	 * using the provided type, position, direction, direction type, and
	 * orientation.
	 * Returns null if the tile type is not recognized or required data is missing.
	 *
	 * @param tileType      The type of the tile as a string (e.g.,
	 *                      "strongtranslation").
	 * @param i             The row index of the tile.
	 * @param j             The column index of the tile.
	 * @param direction     The direction string (may be null for some types).
	 * @param directionType The direction type string (may be null for some types).
	 * @param orientation   The orientation string (for triangle tiles).
	 * @return The created Tile object, or null if the type is not recognized.
	 */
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
				if (orientation != null)
					return new TriangleTile(i, j, Orientation.fromInt(orientation));
			default:
				return null;
		}
	}

	/**
	 * Loads and links all LinkedRotationTiles after all tiles have been created.
	 * For each tile with a "linkedTo" property, sets its linked tile reference.
	 * 
	 * @param reader The JSONFileManager to read linking data from.
	 */
	private void linkRotationTiles(JSONFileManager reader) {
		int index = 1;
		while (true) {
			String baseKey = "tile" + index;
			if (reader.read(baseKey + ".i") == null)
				break;

			int i = (int) reader.read(baseKey + ".i");
			int j = (int) reader.read(baseKey + ".j");

			Object linkedToRaw = reader.read(baseKey + ".linkedTo");

			if (linkedToRaw != null && this.tiles[i][j] instanceof LinkedRotationTile) {
				LinkedRotationTile linkedTile = (LinkedRotationTile) this.tiles[i][j];
				if (linkedToRaw instanceof List<?>) {
					List<?> linkedList = (List<?>) linkedToRaw;
					for (Object obj : linkedList) {
						if (obj instanceof Integer) {
							int linkedIndex = (Integer) obj;
							String linkedKey = "tile" + linkedIndex;
							Integer linkedI = (Integer) reader.read(linkedKey + ".i");
							Integer linkedJ = (Integer) reader.read(linkedKey + ".j");
							if (linkedI != null && linkedJ != null) {
								Tile tile = this.tiles[linkedI][linkedJ];
								if (tile != null) {
									linkedTile.addLinkedTile(tile);
								}
							}
						}
					}
				} else if (linkedToRaw instanceof Integer) {
					int linkedIndex = (Integer) linkedToRaw;
					String linkedKey = "tile" + linkedIndex;
					Integer linkedI = (Integer) reader.read(linkedKey + ".i");
					Integer linkedJ = (Integer) reader.read(linkedKey + ".j");
					if (linkedI != null && linkedJ != null) {
						Tile tile = this.tiles[linkedI][linkedJ];
						if (tile != null) {
							linkedTile.addLinkedTile(tile);
						}
					}
				}
			}
			index++;
		}
	}

	/**
	 * Loads all segments from the JSON file using the provided JSONFileManager.
	 * For each segment entry, reads its position and type, and places it on the
	 * corresponding node in the graph.
	 * 
	 * @param reader The JSONFileManager to read segment data from.
	 * @throws RuntimeException if a segment cannot be placed (node not found).
	 */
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

	/**
	 * Places a segment of the given type at the specified node coordinates in the
	 * graph.
	 * 
	 * @param x           The x-coordinate of the node.
	 * @param y           The y-coordinate of the node.
	 * @param segmenttype The type of the segment to place.
	 * @throws RuntimeException if no node is found at the given coordinates.
	 */
	private void placeSegment(int x, int y, int segmenttype) {
		QuadLineNode targetNode = this.graph.getNodeByCoords(x, y);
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
		if (x >= this.tiles.length || y >= this.tiles.length)
			return;
		if (x < 0 || y < 0)
			return;
		if (this.tiles[y][x] == null)
			return;

		this.tiles[y][x].execute(this.graph);

		if (this.isBacktrackingRunning)
			return; // Avoind finishing game by the backtracking

		if (this.graph.isValid()) {
			this.stopTimer();
			notifyObservers(this, null, "GAME_WON");
		}
	}

	public boolean isCompleted() {
		if (this.isBacktrackingRunning)
			return false; // Avoind finishing game by the backtracking
		return this.graph.isValid();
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

	public GraphLabel[] solve(int depth) {
		this.isBacktrackingRunning = true;

		QuadLineBacktracking backtracker = new QuadLineBacktracking(this.graph);
		final GraphLabel[] solution = backtracker.solve(depth);

		this.isBacktrackingRunning = false;
		return solution;
	}

	// Displaying methods
	@SuppressWarnings("unused")
	public void displaySolution(GraphLabel[] solution) {
		if (solution.length == 0) {
			// System.out.println("NO SOLUTION FOUND.");
			return;
		}

		// System.out.println("SOLUTION:");

		for (GraphLabel label : solution) {
			// System.out.println("\t- " + label.toString());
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

	/**
	 * Resets the current level to its initial state.
	 * <p>
	 * Reinstantiates the tile matrix and the graph, resets the elapsed time to
	 * zero, and restarts the timer.
	 * Then notifies observers with the appropriate action depending on the level
	 * origin:
	 * <ul>
	 * <li><b>LEVEL_EDITOR_RESET</b> if the level comes from the editor
	 * (assets/levelfromeditor)</li>
	 * <li><b>LEVEL_RESET</b> otherwise (classic level)</li>
	 * </ul>
	 * This notification allows the model and view to reload the level from the
	 * correct source.
	 * </p>
	 */
	public void resetLevel() {
		this.tiles = new Tile[getSize()][getSize()];
		this.graph = new QuadLineGraph(this);

		// this.undo.clear();
		// this.redo.clear();

		this.elapsedTime = 0;
		this.timer.restart();

		if (isEditorLevel) {
			notifyObservers(this, null, "LEVEL_EDITOR_RESET");
		} else {
			notifyObservers(this, null, "LEVEL_RESET");
		}
	}

	/**
	 * Saves the current level state to a JSON file in the assets/levelfromeditor
	 * directory.
	 * <p>
	 * For each non-null tile, saves its properties (position, type, direction,
	 * etc.)
	 * as well as the properties of each side (garage, locked, accepted segment
	 * type).
	 * Segments present on nodes are also saved with their position and type.
	 * </p>
	 *
	 * @param fileName The name of the file (without the .json extension) in which
	 *                 to save the level.
	 * @param tiles    The matrix of tiles to save.
	 */
	public void save(String fileName, Tile[][] tiles) {
		JSONFileManager manager = new JSONFileManager("assets/levelfromeditor/" + fileName + ".json");

		manager.create();
		int tileindex = 1;
		for (int i = 0; i < tiles.length; i++) {
			for (int j = 0; j < tiles[i].length; j++) {
				Tile tile = tiles[i][j];
				if (tile == null)
					continue;

				Map<String, Object> tileData = new HashMap<>();
				tileData.put("i", i);
				tileData.put("j", j);

				if (tile instanceof RotationTile) {
					tileData.put("tiletype", "rotation");
					tileData.put("directionType", ((RotationTile) tile).getDirectionTypeString());
				} else if (tile instanceof WeakTranslationTile) {
					tileData.put("tiletype", "weaktranslation");
					tileData.put("direction", ((WeakTranslationTile) tile).getDirection().toString());
				} else if (tile instanceof StrongTranslationTile) {
					tileData.put("tiletype", "strongtranslation");
					tileData.put("direction", ((StrongTranslationTile) tile).getDirection().toString());
				}

				List<Map<String, Object>> sides = new ArrayList<>();
				QuadLineNode[] edges = tile.getEdges();
				for (QuadLineNode edge : edges) {
					if (edge == null)
						continue;
					Map<String, Object> sideData = new HashMap<>();
					if (edge instanceof QuadLineGarageNode) {
						QuadLineGarageNode garageNode = (QuadLineGarageNode) edge;
						sideData.put("isGarage", true);
						sideData.put("isLocked", garageNode.getIsLocked());
						if (garageNode.getSegmentTypeAccepted() == SegmentType.ZERO) {
							sideData.put("type", 0);
						} else if (garageNode.getSegmentTypeAccepted() == SegmentType.ONE) {
							sideData.put("type", 1);
						} else if (garageNode.getSegmentTypeAccepted() == SegmentType.TWO) {
							sideData.put("type", 2);
						} else if (garageNode.getSegmentTypeAccepted() == SegmentType.THREE) {
							sideData.put("type", 3);
						} else if (garageNode.getSegmentTypeAccepted() == SegmentType.KEY) {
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
				if (tile == null)
					continue;
				QuadLineNode[] edges = tile.getEdges();
				for (QuadLineNode edge : edges) {
					if (edge == null)
						continue;
					if (edge.getCurrentContent() != null) {
						Segment segment = (Segment) edge.getCurrentContent();
						Map<String, Object> segmentData = new HashMap<>();
						segmentData.put("x", edge.getIPos());
						segmentData.put("y", edge.getJPos());

						if (segment.getType() == SegmentType.ZERO) {
							segmentData.put("segmenttype", 0);
						} else if (segment.getType() == SegmentType.ONE) {
							segmentData.put("segmenttype", 1);
						} else if (segment.getType() == SegmentType.TWO) {
							segmentData.put("segmenttype", 2);
						} else if (segment.getType() == SegmentType.THREE) {
							segmentData.put("segmenttype", 3);
						} else if (segment.getType() == SegmentType.KEY) {
							segmentData.put("segmenttype", 4);
						}

						segmentData.put("isHeavy", segment.isHeavy());
						manager.writeLine("Segment" + segmentIndex++, segmentData);
					}
				}
			}
		}
	}
}
