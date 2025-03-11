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
		if (i == 4 && j == 5) this.currentSegment = new Segment(1, false);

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
		} 
	
		if (this.currentSegment == null) {
			return;
		} else {
			System.out.println("[NO ERROR] segment detected on  " + this);
		}
	
		Node nextNode = this.paths.get(path);
		System.out.println("[DEBUG] Moving segment from " + this + " to " + nextNode);
	
		nextNode.setNext(this.currentSegment);
		this.currentSegment = null; 
	}

	public void setNext(Segment next) {
		System.out.println("[DEBUG] setNext() appelé sur " + this + " avec segment: " + next);
		this.nextSegment = next;
	}

	public void update() {
		System.out.println("le segment" + this.currentSegment+"est remplace par " + this.nextSegment);
		if (this.nextSegment != null) {
			this.currentSegment = this.nextSegment;
		}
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
