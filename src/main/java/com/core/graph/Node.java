package com.core.graph;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import java.util.HashMap;
import java.util.Map;

public class Node<T> {
	private int[] coords;

	private HashMap<GraphLabel, Node<T>> paths;

	/* This mechanic is similar to the one used for cells automata.
	 * The goal here is to achieve a save of all the next segments 
	 * position without having to instantiate a second version of
	 * all the level tiles.
	 *
	 * This is known as the read and write mechanism.
	*/
	private T currentContent = null;
	private T nextContent = null;

	public Node(int i, int j) {
		this.coords = new int[]{i, j};

		// To test
		/*if (i == 3 && j == 4) {
			this.currentContent = new Segment(SegmentType.ONE, false);
			System.out.println("[DEBUG] Segment ajouté au Node (" + i + ", " + j + ")");
		}*/

		this.paths = new HashMap<GraphLabel, Node<T>>();
	}

	// Getters
	public int[] getCoords() { return this.coords; }
	public int getIPos() { return this.coords[0]; }
	public int getJPos() { return this.coords[1]; }

	public T getCurrentContent() { return this.currentContent; }
	public T getNextContent() { return this.nextContent; }
	
	public HashMap<GraphLabel, Node<T>> getPaths() { return this.getPaths(); }

	// Node logic
	public void bind(GraphLabel label, Node<T> to) {
		this.paths.put(label, to);
	}

	public void moveSeg(GraphLabel path) {
		if (!this.paths.containsKey(path)) return;

		this.paths.get(path).setNext(this.currentContent);
	}

	public void setNext(T next) {
		this.nextContent = next;
	}

	public void update() {
		this.currentContent = this.nextContent;
		this.nextContent = null;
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
		final String firstLine = "Node: (" + this.coords[0] + ", " + this.coords[1] + ")" + (this.currentContent != null ? ": has segment" : "");

		String links = "";

		for (GraphLabel key : this.paths.keySet()) {
			final Node linkedNode = this.paths.get(key);

			links += "\t" + key + " -> Node: (" + linkedNode.coords[0] + ", " + linkedNode.coords[1] + ")\n";
		}

		return firstLine + "\n" + links;
	}
}
