package com.core.graph;

import java.util.HashSet;
import java.util.Set;

import java.util.ArrayList;

import com.core.Level;
import com.core.segments.Segment;
import com.core.segments.SegmentType;
import com.core.tiles.Tile;
import com.util.graph.Graph;
import com.util.graph.GraphLabel;

/**
 * The {@code QuadLineGraph} class extends a generic {@link Graph} using {@link QuadLineNode} elements.
 * It represents the main data structure for the game, providing additional logic such as
 * movement execution and validation of the graph state.
 *
 * This class is specifically designed for use in the QuadLine game, where segments are moved across
 * nodes based on directional labels (actions), and it interacts closely with a {@link Level} instance.
 *
 * @see Graph
 * @see QuadLineNode
 * @see GraphLabel
 * @see Segment
 * @see Level
 *
 * @author Maxence ABRILE
 * @author Sarah EL MAHBOUB
 * @author Mohamed IBRIR
 * @author Marc YOUNAN
 * @since 2025-03-22
 */
public class QuadLineGraph extends Graph<QuadLineNode> {
	private Level level;

	public QuadLineGraph(Level level) {
		super();
		this.nodes = new ArrayList<QuadLineNode>();
		this.level = level;
	}

	// QuadLineGraph logic

	/**
	 * The main method of the game.
	 * It moves all segments according to some conditions and
	 * a label (which is the key to go from a node to another).
	 * 
	 * @param label GraphLabel
	 * 
	 * @return void
	 * 
	 * @author Maxence ABRILE
	 * @author Sarah El MAHBOUB
	 * @since 2025-03-22
	 */
	public void execute(GraphLabel label, boolean saveState) {
		if (saveState) {
			level.saveState();
		}

		if (this.isLevelSolved() && label.isDirectAction())
			return;

		for (int k = 0; k < this.nodes.size(); k++) {
			QuadLineNode currentNode = this.nodes.get(k);
			Segment segment = currentNode.getCurrentContent();

			if (segment == null)
				continue;

			if (currentNode instanceof QuadLineGarageNode) {
				QuadLineGarageNode garageNode = (QuadLineGarageNode) currentNode;
				if (garageNode.getCurrentContent() != null && garageNode.getIsLocked()
						&& garageNode.getCurrentContent().getType() == SegmentType.KEY) {
					garageNode.unLock();
				}
			}

			// Teleportation logic
			if (currentNode instanceof QuadLineTeleportationNode) {
				QuadLineTeleportationNode teleportNode = (QuadLineTeleportationNode) currentNode;
				teleportNode.checkForTeleportation();
			}

			if (!segment.isHeavy()) {
				currentNode.moveSeg(label);
				continue;
			}
		}

		for (int k = 0; k < this.nodes.size(); k++) {
			this.nodes.get(k).update();
		}
	}

	/**
	 * Retrieves a node by its coordinates.
	 *
	 * @param i X-coordinate
	 * @param j Y-coordinate
	 * @return The node at the specified coordinates, or null if not found
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@Override
	public QuadLineNode getNodeByCoords(int i, int j) {
		for (int k = 0; k < this.nodes.size(); k++) {
			final QuadLineNode node = this.nodes.get(k);

			if (node.getCoords()[0] == i && node.getCoords()[1] == j) {
				return node;
			}
		}
		return null;
	}

	/**
	 * Checks the validity of the graph,
	 * or in other words, checks if every segment is
	 * well positioned.
	 * 
	 * @return boolean
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public boolean isValid() {
		for (QuadLineNode node : this.nodes) {

			if (!node.isValid())
				return false;
		}

		return true;
	}

	/**
	 * Checks if a list of labels is a valid solution.
	 * 
	 * @param paths ArrayList<GraphLabel>
	 * 
	 * @return boolean
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public boolean isValidSolution(final ArrayList<GraphLabel> paths) {
		for (int i = 0; i < paths.size(); i++) {
			this.execute(paths.get(i), false);
		}

		final boolean isValidSolution = this.isValid();

		for (int i = paths.size() - 1; i >= 0; i--) {
			this.execute(paths.get(i).getReversedAction(), false);
		}
		return isValidSolution;
	}

	/**
	 * [FOR BACKTRACKING]
	 * Returns all move having an influence on segments.
	 * 
	 * The influence is defined as below:
	 * Each segment can be move with a certain action :
	 * - Translation
	 * - Rotation
	 * - ...
	 * 
	 * So, we'll get every move a segment can do or more
	 * precisley, every position where a segment can be
	 * thrown by its node.
	 * Moreover, for some Duplicate State Pruning optimisation
	 * reasons, we'll delete every translation already exists
	 * with the same direction.
	 * 
	 * @return GraphLabel[]
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public GraphLabel[] getPossibleMoves(ArrayList<GraphLabel> currentPath) {
		boolean[][] isTranslationDirectionPresent = new boolean[][] {
				{ false, false, false, false }, // Weak (TOP, RIGHT, BOTTOM, LEFT)
				{ false, false, false, false } // Strong (TOP, RIGHT, BOTTOM, LEFT)
		};

		for (GraphLabel action : currentPath) {
			this.execute(action, false);
		}

		Set<GraphLabel> paths = new HashSet<>();

		for (QuadLineNode node : this.nodes) {
			if (!node.hasContent())
				continue;

			for (GraphLabel label : node.getPathKeys()) {
				if (!label.isDirectAction())
					continue;

				if (label.isStrongTranslation() || label.isWeakTranslation()) {
					int strongWeakIndex = label.isStrongTranslation() ? 1 : 0;
					int tabIndex = -1;

					switch (processTranslationDirection(node.getIPos(), node.getJPos(), label)) {
						case UP: {
							tabIndex = 0;
							break;
						}
						case RIGHT: {
							tabIndex = 1;
							break;
						}
						case DOWN: {
							tabIndex = 2;
							break;
						}
						case LEFT: {
							tabIndex = 3;
							break;
						}
						default: {
							tabIndex = -1;
							break;
						}
					}
					;

					if (tabIndex != -1 && !isTranslationDirectionPresent[strongWeakIndex][tabIndex]) {
						paths.add(label);
						isTranslationDirectionPresent[strongWeakIndex][tabIndex] = true;
					}

					continue;
				}

				paths.add(label);
			}
		}

		for (int i = currentPath.size() - 1; i >= 0; i--) {
			this.execute(currentPath.get(i).getReversedAction(), false);
		}

		return paths.toArray(GraphLabel[]::new);
	}

	/**
	 * Determines the direction of a translation move based on the starting position and
	 * the coordinates in the given {@link GraphLabel}.
	 *
	 * @param startI The starting row index (Y).
	 * @param startJ The starting column index (X).
	 * @param label The action label indicating the target coordinates.
	 * @return The {@link Tile.Direction} of the translation, or {@code null} if undefined.
	 */
	public Tile.Direction processTranslationDirection(final int startI, final int startJ, final GraphLabel label) {
		// i = line = Y ; j = column = X
		final int x0 = startJ;
		final int y0 = startI;

		final int x1 = label.getCoords()[0]; // column
		final int y1 = label.getCoords()[1]; // line

		if (x0 < x1)
			return Tile.Direction.RIGHT;
		if (x0 > x1)
			return Tile.Direction.LEFT;
		if (y0 < y1)
			return Tile.Direction.DOWN;
		if (y0 > y1)
			return Tile.Direction.UP;

		return null;
	}

	/**
	 * Prints all the nodes in the graph to the console.
	 * Primarily used for debugging.
	 */
	public void display() {
		System.out.println("---------- Graph nodes ----------");
		for (int i = 0; i < this.nodes.size(); i++) {
			QuadLineNode node = this.nodes.get(i);

			if (this.nodes.get(i) instanceof QuadLineGarageNode) {
				System.out.println(
						((QuadLineGarageNode) node).toString());
			}
			if (this.nodes.get(i) instanceof QuadLineNode) {
				System.out.println(
						((QuadLineNode) node).toString());
			}
		}
	}

	/**
	 * Clears the content of all nodes in the graph, including garage-specific resets.
	 */
	public void clear() {
		for (QuadLineNode node : this.nodes) {
			if (node instanceof QuadLineGarageNode) {
				((QuadLineGarageNode) node).clear();
			}
		}
		for (QuadLineNode node : this.nodes) {
			node.clear();
		}
	}

	/**
	 * Checks if the level is solved.
	 * The level is considered solved if all {@link QuadLineGarageNode} elements
	 * are in a valid state.
	 *
	 * @return {@code true} if the level is solved; {@code false} otherwise.
	 */
	public boolean isLevelSolved() {
		for (QuadLineNode node : this.nodes) {
			if (node instanceof QuadLineGarageNode) {
				QuadLineGarageNode garage = (QuadLineGarageNode) node;
				if (!garage.isValid()) {
					return false;
				}
			}
		}

		return true;
	}
}
