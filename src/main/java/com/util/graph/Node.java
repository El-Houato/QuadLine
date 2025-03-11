package com.util.graph;

import com.core.segments.Segment;
import com.core.segments.SegmentType;

import java.util.Set;
import java.util.HashMap;

public class Node<T> {
	private boolean hasContentChanged = false;

	protected int[] coords;

	protected HashMap<GraphLabel, Node<T>> paths;

	/* This mechanic is similar to the one used for cells automata.
	 * The goal here is to achieve a save of all the next segments 
	 * position without having to instantiate a second version of
	 * all the level tiles.
	 *
	 * This is known as the read and write mechanism.
	*/
	protected T currentContent = null;
	protected T nextContent = null;

	public Node(int i, int j) {
		this.coords = new int[]{i, j};

		this.paths = new HashMap<GraphLabel, Node<T>>();
	}

	// Getters
	public int[] getCoords() { return this.coords; }
	public int getIPos() { return this.coords[0]; }
	public int getJPos() { return this.coords[1]; }

	public T getCurrentContent() { return this.currentContent; }
	public T getNextContent() { return this.nextContent; }

	public Set<GraphLabel> getPathKeys() { return this.paths.keySet(); }

	public boolean isEmpty() { return this.nextContent != null; }
	
	public HashMap<GraphLabel, Node<T>> getPaths() { return this.paths; }

	// Setters
	public void setPaths(HashMap<GraphLabel, Node<T>> newPaths) { this.paths = newPaths; }

	// Node logic
	public void bind(GraphLabel label, Node<T> to) {
		this.paths.put(label, to);
	}

	public void moveSeg(GraphLabel path) {
		if (!this.paths.containsKey(path)) return;

		this.paths.get(path).setNext(this.currentContent);

		this.hasContentChanged = true;
	}

	public void setNext(T next) {
		this.nextContent = next;

		this.hasContentChanged = true;
	}

	public void update() {
		if (!this.hasContentChanged) return;
		
		this.currentContent = this.nextContent;
		this.nextContent = null;

		this.hasContentChanged = false;
	}

	// Displaying methods
	@Override
	public String toString() {
		final String firstLine = "Node: (" + this.coords[0] + ", " + this.coords[1] + ")" + (this.currentContent != null ? ": has content" : "");

		// String links = "";

		// for (GraphLabel key : this.paths.keySet()) {
		// 	final Node linkedNode = this.paths.get(key);

		// 	links += "\t" + key + " -> Node: (" + linkedNode.coords[0] + ", " + linkedNode.coords[1] + ")\n";
		// }

		return firstLine;

		// + "\n" + links;
	}
}
