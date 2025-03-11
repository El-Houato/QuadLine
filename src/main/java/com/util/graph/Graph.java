package com.util.graph;

import java.util.ArrayList;

import com.core.segments.Segment;

import java.util.Set;
import java.util.HashMap;

public class Graph<T extends Node> {
	protected ArrayList<T> nodes;

	public Graph() {
		this.nodes = new ArrayList<T>();
	}

	public ArrayList<T> getNodes(){ return nodes; }

	public void addNode(int i, int j) {
		final T node = (T) new Node(i, j);

		if (this.nodeExists(node)) return;

		this.nodes.add(node);
	}

	public void addNode(T node) {
		if (this.nodeExists(node)) return;

		this.nodes.add(node);
	}

	public void addNodes(T... nodes) {
		for (int i = 0; i < nodes.length; i++) {
			if (this.nodeExists(nodes[i])) continue;
			
			this.nodes.add(nodes[i]);
		}
	}

	public void replaceNode(T newNode) {
		for (int k = 0; k < this.nodes.size(); k++) {
			final Node oldNode = this.nodes.get(k);

			if (oldNode.equals(newNode)) {
				System.out.println("NODE FOUND");

				HashMap<GraphLabel, T> paths = oldNode.getPaths();

				// Set old bindings to new node
				newNode.setPaths(paths);

				// Replace old node by the new one
				this.nodes.set(k, newNode);

				// Get all nodes binded to the old node to 
				// reset the bind and put it on the new one
				for (GraphLabel path : paths.keySet()) {
					System.out.println(path.toString());
					
					if (!path.isDirectAction()) {

						T back_cell = paths.get(path);
						if (back_cell == null) continue;

						back_cell.getPaths().put(path.getReversedAction(), newNode);
					}
				}

				break;
			}
		}
	}

	public Node getNodeByCoords(int i, int j) {
		for (int k = 0; k < this.nodes.size(); k++) {
			final T node = this.nodes.get(k);
			
			if (node.getCoords()[0] == i && node.getCoords()[1] == j) {
				return node;
			}
		}

		return null;
	}

	public ArrayList<T> getNodesByYAxis(int x) {
		final ArrayList<T> nodes = new ArrayList<T>();

		for (int k = 0; k < this.nodes.size(); k++) {
			final T node = this.nodes.get(k);

			if (node.getJPos() == x) {
				nodes.add(node);
			}
		}

		return nodes;
	}

	public ArrayList<T> getNodesByXAxis(int y) {
		final ArrayList<T> nodes = new ArrayList<T>();

		for (int k = 0; k < this.nodes.size(); k++) {
			final T node = this.nodes.get(k);

			if (node.getIPos() == y) {
				nodes.add(node);
			}
		}

		return nodes;
	}

	public void removeNode(T node) {
		this.nodes.remove(node);
	}

	public void bindNodes(T from, GraphLabel label, T to) {
		from.bind(label, to);
	}

	public boolean nodeExists(T node) {
		for (int i = 0; i < this.nodes.size(); i++) {
			if (this.nodes.get(i).equals(node)) return true;
		}

		return false;
	}

	// Displaying methods
	public void display() {
		System.out.println("---------- Graph nodes ----------");
		for (int i = 0; i < this.nodes.size(); i++) {
			System.out.println(this.nodes.get(i).toString());
		}
	}
}