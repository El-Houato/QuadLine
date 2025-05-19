package com.util.graph;

import com.util.Verbose;

import java.util.Set;
import java.util.HashMap;

/**
 * Represents a node in a graph with coordinates and paths to other nodes.
 * Uses a read-write mechanism for segment movement.
 * 
 * @param <T> The type of content stored in the node.
 * 
 * @author Maxence ABRILE
 * @since 2025-03-22
 */
public class Node<T> implements Verbose {
	@SuppressWarnings("unused")
	private boolean hasContentChanged = false;

	protected int[] coords;

	protected HashMap<GraphLabel, Node<T>> paths;

	// Stores current and next content for read-write updates.
	protected T currentContent = null;
	protected T nextContent = null;

	/**
	 * Constructs a node with given coordinates.
	 * 
	 * @param i The x-coordinate
	 * @param j The y-coordinate
	 */
	public Node(int i, int j) {
		this.coords = new int[] { i, j };
		this.paths = new HashMap<>();
	}

	public int[] getCoords() {
		return this.coords;
	}

	public int getIPos() {
		return this.coords[0];
	}

	public int getJPos() {
		return this.coords[1];
	}

	public T getCurrentContent() {
		return this.currentContent;
	}

	public boolean hasContent() {
		return this.currentContent != null;
	}

	public T getNextContent() {
		return this.nextContent;
	}

	public Set<GraphLabel> getPathKeys() {
		return this.paths.keySet();
	}

	public boolean isEmpty() {
		return this.nextContent == null;
	}

	public HashMap<GraphLabel, Node<T>> getPaths() {
		return this.paths;
	}

	/**
	 * Sets the paths of this node.
	 * 
	 * @param newPaths The new paths mapping.
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void setPaths(HashMap<GraphLabel, Node<T>> newPaths) {
		this.paths = newPaths;
	}

	/**
	 * Binds another node to this node with a given label.
	 * 
	 * @param label The label of the connection.
	 * @param to    The node to bind.
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void bind(GraphLabel label, Node<T> to) {
		this.paths.put(label, to);
	}

	/**
	 * Moves the segment following a specific path.
	 * 
	 * @param path The path label indicating the direction of movement.
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void moveSeg(GraphLabel path) {
		if (!this.paths.containsKey(path))
			return;

		// this.log("Moving content to (" + this.paths.get(path).coords[1] + ", " +
		// this.paths.get(path).coords[0] + "): " + this.currentContent);

		Node<T> destinationNode = this.paths.get(path);
		destinationNode.setNext(this.currentContent);

		this.currentContent = null;
		this.hasContentChanged = true;
	}

	/**
	 * Sets current content of this node.
	 * 
	 * @param content
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void setContent(T content) {
		// this.log("Setting content: " + content);
		this.currentContent = content;

		this.hasContentChanged = true;
	}

	/**
	 * Sets the next content for this node.
	 * 
	 * @param next The next content.
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void setNext(T next) {
		// this.log("Setting next content: " + next);

		this.nextContent = next;
		this.hasContentChanged = true;
	}

	/**
	 * Updates the node's content by applying the next content.
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void update() {
		if (this.nextContent == null)
			return;

		// this.log("Updating contents (" + this.coords[1] + ", " + this.coords[0] + "):
		// " + this.currentContent + " -> " + this.nextContent);

		this.currentContent = this.nextContent;
		this.nextContent = null;
		this.hasContentChanged = false;
	}

	/**
	 * Returns a string representation of this node.
	 * 
	 * @return A string describing the node.
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@Override
	public String toString() {
		return "Node: (" + this.coords[0] + ", " + this.coords[1] + ")"
				+ (this.currentContent != null ? ": has content" : "");
	}
}
