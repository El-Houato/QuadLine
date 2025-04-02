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

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Stack;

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
	private void addTile(Tile tile) {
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

		loadTiles(reader);
		linkRotationTiles(reader);
		handleGarages(reader);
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

			Tile newTile = createTile(tileType, i, j, direction);
			if (newTile != null)
				this.addTile(newTile);

			index++;
		}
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

	private void handleGarages(JSONFileManager reader) {
		int index = 1;
		while (true) {
			String baseKey = "tile" + index;
			if (reader.read(baseKey + ".i") == null)
				break;

			int i = (int) reader.read(baseKey + ".i");
			int j = (int) reader.read(baseKey + ".j");

			List<Map<String, Object>> sides = (List<Map<String, Object>>) reader.read(baseKey + ".sides");
			if (sides != null) {
				for (int sideIndex = 0; sideIndex < sides.size(); sideIndex++) {
					if ((boolean) sides.get(sideIndex).getOrDefault("isGarage", false)) {
						createGarageNode(i, j, sideIndex);
					}
				}
			}

			index++;
		}
	}

	private void createGarageNode(int i, int j, int sideIndex) {
		int nodeX = i * 2;
		int nodeY = j * 2;

		switch (sideIndex) {
			case 0:
				nodeX -= 1;
				break; // Gauche
			case 1:
				nodeX += 1;
				break; // Droite
			case 2:
				nodeY -= 1;
				break; // Haut
			case 3:
				nodeY += 1;
				break; // Bas
			default:
				System.out.println("Erreur : index de côté inconnu pour la tuile (" + i + ", " + j + ")");
				return;
		}
		QuadLineGarageNode garage = new QuadLineGarageNode(nodeX, nodeY);
		this.graph.replaceNode(garage);

		System.out.println("GarageNode créé à (" + nodeX + ", " + nodeY + ")");
		if (this.graph.getNodeByCoords(nodeX, nodeY) instanceof QuadLineGarageNode) {
			System.out.println("GarageNode correctement enregistré !");
		} else {
			System.out.println("Erreur : GarageNode non trouvé après remplacement !");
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

			this.placeSegment(segmentX, segmentY);
			index++;
		}
	}

	private void placeSegment(int x, int y) {
		Node targetNode = this.graph.getNodeByCoords(x, y);

		if (targetNode != null) {
			targetNode.setContent(new Segment(SegmentType.ONE, false)); // On place le segment
			System.out.println("Segment placed: " + targetNode.getCurrentContent());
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
		this.graph.execute(new GraphLabel(2 * 2, 2 * 2, GraphLabel.Action.DIRECT_ROTATION));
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

	public void undoAction() {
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

}