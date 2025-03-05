package com.core.graph;

import com.util.graph.*;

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

	public GraphLabel[] getPossibleMoves() {
		for (QuadLineNode node : this.nodes) {
			if (node.isEmpty()) continue;			
		}

		return null;
	}
}