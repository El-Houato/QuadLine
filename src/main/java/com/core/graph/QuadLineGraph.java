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
		// System.out.println("[DEBUG] execute() called with label: " + label);
		// Read and write algorithm (like cells automata)

		for (int k = 0; k < this.nodes.size(); k++) {
			QuadLineNode currentNode = this.nodes.get(k);
			Segment segment = currentNode.getCurrentContent();

			if (segment == null) continue;

			// System.out.println("[DEBUG] un segment a ete trouve (" + currentNode.getIPos() + ", " + currentNode.getJPos() + ")");

			if (!segment.isHeavy()) {
				// System.out.println("Not heavy");
				currentNode.moveSeg(label);
				continue;
			} 

			// System.out.println("Heavy");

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
			this.display();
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

			for (GraphLabel label : node.getPathKeys()) {
				paths.add(label.copy());
			}
		}

		return paths.toArray(GraphLabel[]::new);
	}
}