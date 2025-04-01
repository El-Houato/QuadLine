package com.core.graph;

import com.util.graph.*;

import java.util.HashSet;
import java.util.Set;

import java.util.ArrayList;

import com.core.segments.*;

import com.model.UndoRedoModel;

/**
 * QuadLineGraph class extends a Graph with QuadLineNodes
 * So it's a graph with more functions like execute and using only Nodes and Segements
 * 
 * @author Maxence ABRILE
 * @author Sarah El MAHBOUB
 * @since 2025-03-22
*/
public class QuadLineGraph extends Graph<QuadLineNode> {

	public QuadLineGraph() {
		super();
		this.nodes = new ArrayList<QuadLineNode>();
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
	public void execute(GraphLabel label, UndoRedoModel u) {
		if (isLevelSolved()) {
			System.out.println("Level Solved");
			return; 
		}
		for (int k = 0; k < this.nodes.size(); k++) {
			QuadLineNode currentNode = this.nodes.get(k);
			Segment segment = currentNode.getCurrentContent();

			if (segment != null) {
				System.out.println("[DEBUG] Segment trouvé à la position : " + currentNode.getCoords()[0] + ", " + currentNode.getCoords()[1]);
			}

			if (segment == null) continue;
			if (!segment.isHeavy()) {
				currentNode.moveSeg(label);
				continue;
			}
			
			//Teleportation logic
			if (currentNode instanceof QuadLineTeleportationNode) {
                QuadLineTeleportationNode teleportNode = (QuadLineTeleportationNode) currentNode;
                teleportNode.checkForTeleportation();
            }

			GraphLabel reverse = label.getReversedAction();
			QuadLineNode previousNode = (QuadLineNode) currentNode.getPaths().get(reverse); 

			if (
				previousNode != null &&
				previousNode.getNextContent() == currentNode.getCurrentContent()
			) {
				System.out.println("[DEBUG] Double mouvement détecté sur " + currentNode);
				currentNode.moveSeg(label);
			}
		}

		for (int k = 0; k < this.nodes.size(); k++) {
			System.out.println("appel sur node " + k);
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
		for (int i = 0; i < paths.size(); i++) {
			this.execute(paths.get(i), null);
			this.display();
		}

		final boolean isValidSolution = this.isValid();

		for (int i = paths.size() - 1; i >= 0 ; i--) {
			this.execute(paths.get(i).getReversedAction(), null);
		}

		return isValidSolution;
	}

	/**
	 * [FOR BACKTRACKING]
	 * Returns all move having an influence on segments.
	 * 
	 * @return GraphLabel[] 
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	*/
	public GraphLabel[] getPossibleMoves() {
		Set<GraphLabel> paths = new HashSet<GraphLabel>();

		for (QuadLineNode node : this.nodes) {
			if (node.isEmpty()) continue;

			for (GraphLabel label : node.getPathKeys()) {
				paths.add(label.copy());
			}
		}

		return new GraphLabel[]{
			new GraphLabel(6, 4, GraphLabel.Action.DIRECT_ROTATION),
			new GraphLabel(6, 4, GraphLabel.Action.INDIRECT_ROTATION),
			new GraphLabel(4, 4, GraphLabel.Action.DIRECT_ROTATION),
			new GraphLabel(4, 4, GraphLabel.Action.INDIRECT_ROTATION)
		};
		
		// return paths.toArray(GraphLabel[]::new);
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

	public boolean isLevelSolved() {
		for (QuadLineNode node : this.nodes) {
			if (node instanceof QuadLineGarageNode) {
				QuadLineGarageNode garage = (QuadLineGarageNode) node;
				System.out.println("Garage trouvé : " + garage);
        		System.out.println("Son contenu : " + garage.getCurrentContent());
        		System.out.println("isValid() renvoie : " + garage.isValid());
				if (!garage.isValid()) {
					System.out.println("je rentre dans La condition");
					return false;  // Un garage n'est pas rempli correctement
				}
			}
		}
		System.out.println("Tout est OKAYYYY");
		return true;  
	}
}