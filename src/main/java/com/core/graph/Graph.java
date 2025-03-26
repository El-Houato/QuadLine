package com.core.graph;

import com.util.Verbose;

import java.util.ArrayList;

import com.core.segments.*;
import com.model.UndoRedoModel;

public class Graph implements Verbose {
	private ArrayList<Node> nodes;

	public Graph() {
		this.nodes = new ArrayList<Node>();
	}

	public void addNode(int i, int j) {
		final Node node = new Node(i, j);

		if (this.nodeExists(node)) return;

		this.nodes.add(node);
	}

	public void addNode(Node node) {
		if (this.nodeExists(node)) return;

		this.nodes.add(node);
	}

	public void addNodes(Node... nodes) {
		for (int i = 0; i < nodes.length; i++) {
			if (this.nodeExists(nodes[i])) continue;

			this.nodes.add(nodes[i]);
		}
	}

	public Node getNodeByCoords(int i, int j) {
		for (int k = 0; k < this.nodes.size(); k++) {
			final Node node = this.nodes.get(k);
			
			if (node.getCoords()[0] == i && node.getCoords()[1] == j) {
				return node;
			}
		}

		return null;
	}

	public ArrayList<Node> getNodesByYAxis(int x) {
		final ArrayList<Node> nodes = new ArrayList<Node>();

		for (int k = 0; k < this.nodes.size(); k++) {
			final Node node = this.nodes.get(k);

			if (node.getJPos() == x) {
				nodes.add(node);
			}
		}

		return nodes;
	}

	public ArrayList<Node> getNodesByXAxis(int y) {
		final ArrayList<Node> nodes = new ArrayList<Node>();

		for (int k = 0; k < this.nodes.size(); k++) {
			final Node node = this.nodes.get(k);

			if (node.getIPos() == y) {
				nodes.add(node);
			}
		}

		return nodes;
	}

	public void removeNode(Node node) {
		this.nodes.remove(node);
	}

	public void bindNodes(Node from, GraphLabel label, Node to) {
		from.bind(label, to);
	}

	public boolean nodeExists(Node node) {
		for (int i = 0; i < this.nodes.size(); i++) {
			if (this.nodes.get(i).equals(node)) return true;
		}

		return false;
	}

	public void execute(GraphLabel label, UndoRedoModel undoRedo) {
		// Read and write algorithm (like cells automata)
		for (int k = 0; k < this.nodes.size(); k++) {
			Node currentNode = this.nodes.get(k);

			if (currentNode != null) {
				Segment currentSegment = currentNode.getCurrentSegment();
				
				if (currentSegment != null && !currentSegment.getIsHeavy() && currentNode.getPaths().containsKey(label)) {
					System.out.println("[DEBUG] Avant moveSeg: " + currentNode + " contient un segment.");
					currentNode.moveSeg(label);
				} 
			}

		}
		for (int k = 0; k < this.nodes.size(); k++) {
			this.nodes.get(k).update();
		}
		//Undo Redo logic:
		undoRedo.getUndo().push(label);
		
		if (!undoRedo.getUndo().empty()) {
			GraphLabel lastUndo = undoRedo.getUndo().peek();
			if (!undoRedo.getRedo().empty()) {
				GraphLabel lastRedo = undoRedo.getRedo().peek();
				if (lastUndo.getReversedAction().getPos() == lastRedo.getReversedAction().getPos()) {
					undoRedo.getRedo().pop();
				}
			}
		}

		if (!undoRedo.getRedo().empty()){
			while(!undoRedo.getRedo().empty()) {
				undoRedo.getRedo().pop();
			}
		}
		else {
			undoRedo.getUndo().push(label);
		}

	}
	
	// Displaying methods
	public void display() {
		this.log("---------- Graph nodes ----------");
		for (int i = 0; i < this.nodes.size(); i++) {
			this.log(this.nodes.get(i).toString());
		}
	}
}