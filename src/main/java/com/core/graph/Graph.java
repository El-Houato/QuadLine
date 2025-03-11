package com.core.graph;

import java.util.ArrayList;

import com.core.segments.*;

public class Graph {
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

	public void execute(GraphLabel label) {
		// Read and write algorithm (like cells automata)
		for (int k = 0; k < this.nodes.size(); k++) {
			Node currentNode = this.nodes.get(k);

			if (currentNode != null) {
				System.out.println("[DEBUG] NODE "+ currentNode.getIPos()+ " " + currentNode.getJPos() + " found");
				Segment currentSegment = currentNode.getCurrentSegment();
				
				if (currentSegment != null && !currentSegment.getIsHeavy() && currentNode.getPaths().containsKey(label)) {
					System.out.println("[DEBUG] Avant moveSeg: " + currentNode + " contient un segment.");
					currentNode.moveSeg(label);
				} 
			}
		}

		System.out.println("[DEBUG] Après execution: Liste des Nodes avec un segment :");
    	for (Node node : this.nodes) {
			if (node.getCurrentSegment() != null) {
				System.out.println(" - " + node);
			}
    	}

		for (int k = 0; k < this.nodes.size(); k++) {
			this.nodes.get(k).update();
		}

		System.out.println("[DEBUG] Après execution: Liste des Nodes avec un segment :");
    	for (Node node : this.nodes) {
			if (node.getCurrentSegment() != null) {
				System.out.println(" - " + node);
			}
    	}
	} 

	/*public void execute(GraphLabel label) {
		// Trouver le Node qui contient le segment
		Node nodeWithSegment = null;
	
		for (Node node : this.nodes) {
			if (node.getCurrentSegment() != null) {
				nodeWithSegment = node;
				break; // On s'arrête dès qu'on trouve un segment
			}
		}
	
		// Si on a trouvé un Node avec un segment, on applique moveSeg()
		if (nodeWithSegment != null) {
			System.out.println("[WALOO] Avant moveSeg: " + nodeWithSegment + " contient un segment.");
			nodeWithSegment.moveSeg(label);
		} else {
			System.out.println("[ERROR] Aucun segment trouvé pour appliquer moveSeg !");
		}
	
		// Mettre à jour les Nodes
		for (Node node : this.nodes) {
			node.update();
		}
	
		// Debug : lister les Nodes avec un segment après exécution
		System.out.println("[DEBUG] Après execution: Liste des Nodes avec un segment :");
		for (Node node : this.nodes) {
			if (node.getCurrentSegment() != null) {
				System.out.println(" - " + node);
			}
		}
	}*/
	

	// Displaying methods
	public void display() {
		System.out.println("---------- Graph nodes ----------");
		for (int i = 0; i < this.nodes.size(); i++) {
			System.out.println(this.nodes.get(i).toString());
		}
	}
}