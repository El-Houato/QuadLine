package com.util.graph;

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
public class Node<T> {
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
		this.coords = new int[]{i, j};
		this.paths = new HashMap<>();
	}

	public int[] getCoords() { return this.coords; }
	public int getIPos() { return this.coords[0]; }
	public int getJPos() { return this.coords[1]; }

	public T getCurrentContent() { return this.currentContent; }

	public T getNextContent() { return this.nextContent; }

	public Set<GraphLabel> getPathKeys() { return this.paths.keySet(); }

	public boolean isEmpty() { return this.nextContent != null; }

	public HashMap<GraphLabel, Node<T>> getPaths() { return this.paths; }

	/**
	 * Sets the paths of this node.
	 * 
	 * @param newPaths The new paths mapping.
	 * 
	 * @author Maxence ABRILE
 	 * @since 2025-03-22
	 */
	public void setPaths(HashMap<GraphLabel, Node<T>> newPaths) { this.paths = newPaths; }

	/**
	 * Binds another node to this node with a given label.
	 * 
	 * @param label The label of the connection.
	 * @param to The node to bind.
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
    if (!this.paths.containsKey(path)) return;
    System.out.println("Contenu actuel avant déplacement : " + this.currentContent);
    this.paths.get(path).setNext(this.currentContent);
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
		//! Changement effectué ici
		this.currentContent = content;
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
		System.out.println(this.hasContentChanged);
		if (!this.hasContentChanged) {
			System.out.println("le res est null" + hasContentChanged);
			return;
		}
		System.out.println("rentre dans update : ");
		System.out.println("avant " + this.currentContent);
		this.currentContent = this.nextContent;
		System.out.println("apres " + this.currentContent);
		this.nextContent = null;
		this.hasContentChanged = false;
		System.out.println("Sors de update");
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
		return "Node: (" + this.coords[0] + ", " + this.coords[1] + ")" + (this.currentContent != null ? ": has content" : "");
	}
}
