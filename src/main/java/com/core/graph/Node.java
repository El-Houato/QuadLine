package com.core.graph;

import java.util.HashMap;

public class Node {
	private int[] coords;

	private HashMap<String, Node> paths;

	/* This mechanic is similar to the one used for cells automata.
     * The goal here is to achieve a save of all the next segments 
     * position without having to instantiate a second version of
     * all the level tiles.
     *
     * This is known as the read and write mechanism.
    */
    // current Segment
    // nextSegment

	public Node(int i, int j) {
		this.coords = new int[]{i, j};

		this.paths = new HashMap<String, Node>();
	}

	// Getters
	public int[] getCoords() { return this.coords; }

	// Node logic
	public void bind(String label, Node to) {
		this.paths.put(
			this.coords[0] + "_" + this.coords[1] + "-" + label,
			to
		);
	}

	public void update() {
		// next segment becomes current segment
		// next segments = null;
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
    	return "Node: (" + this.coords[0] + ", " + this.coords[1] + ")";
    }
}