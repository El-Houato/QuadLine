package com.core.graph;

import com.util.graph.*;

import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;

import com.core.segments.*;

public class QuadLineGraph extends Graph<QuadLineNode> {

	public QuadLineGraph() {
		super();
		this.nodes = new ArrayList<QuadLineNode>();
	}

	// QuadLineGraph logic
	public void execute(GraphLabel label) {
		System.out.println("[DEBUG] execute() called with label: " + label);
		// Read and write algorithm (like cells automata)

		for (int k = 0; k < this.nodes.size(); k++) {
			QuadLineNode currentNode = this.nodes.get(k);
			Segment segment = currentNode.getCurrentContent();
			
			if (segment == null) continue;

			System.out.println("[DEBUG] un segment a ete trouve");

			if (!currentNode.getCurrentContent().isHeavy()) {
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
			) currentNode.moveSeg(label);
		}

		for (int k = 0; k < this.nodes.size(); k++) {
			this.nodes.get(k).update();
		}
	}

	public boolean isValid() {
		for (QuadLineNode node : this.nodes) {
			if (!node.isValid()) return false;
		}

		return true;
	}

	public boolean isValidSolution(final ArrayList<GraphLabel> paths) {
		for (int i = 0; i < paths.size(); i++) {
			this.execute(paths.get(i));
		}

		final boolean isValidSolution = this.isValid();

		for (int i = paths.size() - 1; i >= 0 ; i--) {
			this.execute(paths.get(i).getReversedAction());
		}

		return isValidSolution;
	}

	public GraphLabel[] getPossibleMoves() {
		Set<GraphLabel> paths = new HashSet<GraphLabel>();

		for (QuadLineNode node : this.nodes) {
			if (node.isEmpty()) continue;

			paths.addAll(node.getPathKeys());
		}

		return paths.toArray(GraphLabel[]::new);
	}
}