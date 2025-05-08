package com.core.graph;

import com.util.graph.*;
import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SoundEffect;

import java.util.HashSet;
import java.util.Set;

import java.util.ArrayList;

import com.core.Level;
import com.core.segments.*;

/**
 * QuadLineGraph class extends a Graph with QuadLineNodes
 * So it's a graph with more functions like execute and using only Nodes and
 * Segements
 * 
 * @author Maxence ABRILE
 * @author Sarah El MAHBOUB
 * @author Mohamed IBRIR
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
	public void execute(GraphLabel label) {
		if (this.isValid() && label.isDirectAction()) { // For the now, next, when the smallest path will be searched, this is statement might be deleted
			return;
		}

		for (int k = 0; k < this.nodes.size(); k++) {
			QuadLineNode currentNode = this.nodes.get(k);
			Segment segment = currentNode.getCurrentContent();

			if (segment == null) continue;

			if(currentNode instanceof QuadLineGarageNode){
				QuadLineGarageNode garageNode = (QuadLineGarageNode) currentNode;
				if (garageNode.getCurrentContent() != null && garageNode.getIsLocked() && garageNode.getCurrentContent().getType() == SegmentType.KEY) {
					garageNode.unLock();
				}
			}

			// Teleportation logic
			if (currentNode instanceof QuadLineTeleportationNode) {
				QuadLineTeleportationNode teleportNode = (QuadLineTeleportationNode) currentNode;
				teleportNode.checkForTeleportation();
			}

			//Undo Redo logic:
			if (!label.isReversedAction()) {
				if (!label.isRedoneAction()) {
					this.level.registerAction(label);
				}
			}

			if (!segment.isHeavy()) {
				currentNode.moveSeg(label);
				continue;
			}

			GraphLabel reverse = label.getReversedAction();
			QuadLineNode previousNode = (QuadLineNode) currentNode.getPaths().get(reverse); 

			if (previousNode == null) continue;

			if (previousNode.getNextContent() != currentNode.getCurrentContent()) continue;
			
			currentNode.moveSeg(label);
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

			if (!node.isValid()) return false;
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
		// System.out.println("START: isValidSolution");
		for (int i = 0; i < paths.size(); i++) {
			this.execute(paths.get(i));

			// System.out.println(paths.get(i));
		}

		final boolean isValidSolution = this.isValid();

		for (int i = paths.size() - 1; i >= 0; i--) {
			this.execute(paths.get(i).getReversedAction());

			// System.out.println(paths.get(i).getReversedAction());
		}

		// System.out.println("END: isValidSolution");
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
	 * So, by getting the indirects movement of each segments,
	 * we obtain all the move they possibly went influenced by
	 * and so all the moves they can now still be influenced.
	 * 
	 * Do by making the indirect ones direct, we should obtain a 
	 * minimal complete list of all movements influencing the game.
	 * 
	 * @return GraphLabel[]
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public GraphLabel[] getPossibleMoves(ArrayList<GraphLabel> currentPath) {
		// Go to the same state as the backtracking
		for (int i = 0; i < currentPath.size(); i++) {
			this.execute(currentPath.get(i));
		}

		Set<GraphLabel> paths = new HashSet<GraphLabel>();

		for (QuadLineNode node : this.nodes) {

			// Excludes all nodes with no segments
			if (!node.hasContent()) continue;

			for (GraphLabel label : node.getPathKeys()) {
				if (label.isDirectAction())
					paths.add(label);

				// if (!label.isDirectAction())
				//	paths.add(label.getReversedAction());
					
			}
		}

		// for (GraphLabel label : paths.toArray(GraphLabel[]::new)) {
		// 	System.out.println(label);
		// }

		// System.out.println("\n\n");

		// Go back to initial state
		for (int i = currentPath.size() - 1; i >= 0; i--) {
			this.execute(currentPath.get(i).getReversedAction());
		}

		return paths.toArray(GraphLabel[]::new);
	}

	public void display() {
		System.out.println("---------- Graph nodes ----------");
		for (int i = 0; i < this.nodes.size(); i++) {
			Node node = this.nodes.get(i);

			if (this.nodes.get(i) instanceof QuadLineGarageNode) {
				System.out.println(
					((QuadLineGarageNode) node).toString()
				);
			}
			if (this.nodes.get(i) instanceof QuadLineNode) {
				System.out.println(
					((QuadLineNode) node).toString()
				);
			}			
		}
	}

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
}