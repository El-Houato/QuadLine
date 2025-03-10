package com.core.graph;

import com.core.segments.Segment;

import java.util.HashMap;

public class Node {
	private int[] coords;

	private HashMap<GraphLabel, Node> paths;

	/* This mechanic is similar to the one used for cells automata.
	 * The goal here is to achieve a save of all the next segments 
	 * position without having to instantiate a second version of
	 * all the level tiles.
	 *
	 * This is known as the read and write mechanism.
	*/
	private Segment currentSegment = null;
	private Segment nextSegment = null;

	public Node(int i, int j) {
		this.coords = new int[]{i, j};

		// To test
		if (i == 1 && j == 2) this.currentSegment = new Segment(1, false);

		this.paths = new HashMap<GraphLabel, Node>();
	}

	// Getters
	public int[] getCoords() { return this.coords; }
	public int getIPos() { return this.coords[0]; }
	public int getJPos() { return this.coords[1]; }

	public Segment getCurrentSegment() { return this.currentSegment; }
	public Segment getNexSegment() { return this.nextSegment; }
	
	public HashMap<GraphLabel, Node> getPaths() { return paths; }

	// Node logic
	public void bind(GraphLabel label, Node to) {
		this.paths.put(label, to);
	}

	public void moveSeg(GraphLabel path) {
		System.out.println("[DEBUG] moveSeg() appelé sur " + this + " avec label " + path);
		if (!this.paths.containsKey(path)) {
			System.out.println("[ERROR] No path found for " + path);
			return;
		} else {
			System.out.println("[NO ERROR] Path found for " + path);
		}
	
		if (this.currentSegment == null) {
			System.out.println("[ERROR] moveSeg() called but no segment on " + this);
			return;
		} else {
			System.out.println("[NO ERROR] segment detected on  " + this);
		}
	
		Node nextNode = this.paths.get(path);
		System.out.println("[DEBUG] Moving segment from " + this + " to " + nextNode);
	
		// Transférer le segment
		nextNode.setNext(this.currentSegment);
		this.currentSegment = null; // On enlève le segment du nœud actuel après l'avoir transféré
	}
	
	
	

	public void setNext(Segment next) {
		this.nextSegment = next;
	}

	public void update() {
		this.currentSegment = this.nextSegment;
		this.nextSegment = null;
	}

	@Override
	public boolean equals(Object o) {
		if (!(o instanceof Node)) return false;

		Node node = (Node) o;

		return (
			this.coords[0] == node.coords[0]
			&& this.coords[1] == node.coords[1]
		);
	}

	@Override
	public String toString() {
		final String firstLine = "Node: (" + this.coords[0] + ", " + this.coords[1] + ")" + (currentSegment != null ? ": has segment" : "");

		String links = "";

		for (GraphLabel key : this.paths.keySet()) {
			final Node linkedNode = this.paths.get(key);

			links += "\t" + key + " -> Node: (" + linkedNode.coords[0] + ", " + linkedNode.coords[1] + ")\n";
		}

		return firstLine + "\n" + links;
	}
}
