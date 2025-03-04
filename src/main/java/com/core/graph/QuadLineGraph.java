package com.core.graph;

import java.util.ArrayList;

import com.core.segments.*;

public class QuadLineGraph extends Graph<Segment> {

	public QuadLineGraph() {
		super();
		this.nodes = new ArrayList<Node<Segment>>();
	}

	// QuadLineGraph logic
	public void execute(GraphLabel label) {
		System.out.println("[DEBUG] execute() called with label: " + label);
		// Read and write algorithm (like cells automata)

		for (int k = 0; k < this.nodes.size(); k++) {
			Node<Segment> currentNode = this.nodes.get(k);
			Segment segment = currentNode.getCurrentContent();
			
			if (segment == null) continue;

			System.out.println("[DEBUG] un segment a ete trouve");

			if (!currentNode.getCurrentContent().isHeavy()) {
				currentNode.moveSeg(label);
				continue;
			} 

			GraphLabel reverse = label.getReversedAction();
			Node<Segment> previousNode = currentNode.getPaths().get(reverse); 

			if (
				previousNode != null &&
				previousNode.getNextContent() == currentNode.getCurrentContent()
			) currentNode.moveSeg(label);
		}

		for (int k = 0; k < this.nodes.size(); k++) {
			this.nodes.get(k).update();
		}
	}
}