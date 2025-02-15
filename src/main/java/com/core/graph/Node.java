package com.core.graph;

import com.core.segments.Segment;

import java.util.HashMap;
import java.util.Map;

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
		if (i == 3 && j == 4) this.currentSegment = new Segment(1, false);

		this.paths = new HashMap<GraphLabel, Node>();
	}

	// Getters
	public int[] getCoords() { return this.coords; }
	public int getIPos() { return this.coords[0]; }
    public int getJPos() { return this.coords[1]; }
	public Segment getCurrentSegment() { return this.currentSegment; }
	public Segment getNexSegment() { return this.nextSegment; }

	// Node logic
	public void bind(GraphLabel label, Node to) {
		this.paths.put(label, to);
	}

	public void moveSeg(GraphLabel path) {
		if (!this.paths.containsKey(path)) return;

		this.paths.get(path).setNext(this.currentSegment);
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

	public GraphLabel getKeyByValue(HashMap<GraphLabel, Node> map, Node value) {
        for (Map.Entry<GraphLabel, Node> entry : map.entrySet()) {
            if (entry.getValue().equals(value)) {
                return entry.getKey();
            }
        }
        return null;
    }
}