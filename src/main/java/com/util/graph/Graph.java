package com.util.graph;

import java.util.ArrayList;
import java.util.HashMap;

// import com.core.graph.QuadLineGarageNode;
// import com.core.graph.QuadLineNode;

/**
 * Implements a graph using nodes.
 *
 * @author Maxence ABRILE
 * @since 2025-03-22
 */
@SuppressWarnings("rawtypes")
public class Graph<T extends Node> {
	protected ArrayList<T> nodes;

	/**
	 * Constructs an empty graph.
	 */
	public Graph() {
		this.nodes = new ArrayList<T>();
	}

	/**
	 * Returns the list of nodes in the graph.
	 *
	 * @return ArrayList of nodes
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public ArrayList<T> getNodes() {
		return nodes;
	}

	/**
	 * Adds a new node to the graph using specified coordinates.
	 *
	 * @param i X-coordinate of the node
	 * @param j Y-coordinate of the node
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@SuppressWarnings("unchecked")
	public void addNode(int i, int j) {
		final T node = (T) new Node(i, j);

		if (this.nodeExists(node))
			return;

		this.nodes.add(node);
	}

	/**
	 * Adds a node to the graph.
	 *
	 * @param node The node to be added
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void addNode(T node) {
		if (this.nodeExists(node))
			return;

		this.nodes.add(node);
	}

	/**
	 * Adds multiple nodes to the graph.
	 *
	 * @param nodes The nodes to be added
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@SuppressWarnings("unchecked")
	public void addNodes(T... nodes) {
		for (int i = 0; i < nodes.length; i++) {
			if (this.nodeExists(nodes[i]))
				continue;

			this.nodes.add(nodes[i]);
		}
	}

	/**
	 * Replaces an existing node with a new one while maintaining connections.
	 *
	 * @param newNode The new node to replace an existing one
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@SuppressWarnings("unchecked")
	public void replaceNode(T newNode) {
		for (int k = 0; k < this.nodes.size(); k++) {
			final T oldNode = this.nodes.get(k);

			if (oldNode.equals(newNode)) {
				// System.out.println("Match found: " + newNode + " = " + oldNode);

				HashMap<GraphLabel, T> paths = oldNode.getPaths();

				// System.out.println(paths);

				// paths.forEach((key, value) -> System.out.println(key + " : " + value));

				// Set old bindings to new node
				newNode.setPaths(paths);

				// Replace old node by the new one
				// if (newNode instanceof QuadLineGarageNode) this.nodes.set(k,
				// (QuadLineGarageNode) newNode);
				// if (newNode instanceof QuadLineNode)
				this.nodes.set(k, newNode);

				// this.nodes.set(k, newNode);

				// Update references in connected nodes
				for (GraphLabel path : paths.keySet()) {
					// System.out.println(path.toString());

					if (!path.isDirectAction()) {
						T back_cell = paths.get(path);
						if (back_cell == null)
							continue;

						back_cell.getPaths().put(path.getReversedAction(), newNode);
					}
				}

				break;
			}
		}
	}

	/**
	 * Retrieves a node by its coordinates.
	 *
	 * @param i y-coordinate
	 * @param j X-coordinate
	 * @return The node at the specified coordinates, or null if not found
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public Node getNodeByCoords(int i, int j) {
		for (int k = 0; k < this.nodes.size(); k++) {
			final T node = this.nodes.get(k);

			if (node.getCoords()[0] == i && node.getCoords()[1] == j) {
				return node;
			}
		}
		return null;
	}

	/**
	 * Retrieves nodes aligned along a specific Y-axis coordinate.
	 *
	 * @param x The Y-axis coordinate
	 * @return A list of nodes along the specified Y-axis
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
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

	/**
	 * Retrieves nodes aligned along a specific X-axis coordinate.
	 *
	 * @param y The X-axis coordinate
	 * @return A list of nodes along the specified X-axis
	 *
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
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

	/**
	 * Removes a node from the graph.
	 *
	 * @param node The node to be removed
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void removeNode(T node) {
		this.nodes.remove(node);
	}

	/**
	 * Creates a directed connection (edge) between two nodes.
	 *
	 * @param from  The starting node
	 * @param label The label representing the edge
	 * @param to    The destination node
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	@SuppressWarnings("unchecked")
	public void bindNodes(T from, GraphLabel label, T to) {
		from.bind(label, to);
	}

	/**
	 * Checks if a given node exists in the graph.
	 *
	 * @param node The node to check
	 * @return True if the node exists, otherwise false
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public boolean nodeExists(T node) {
		for (int i = 0; i < this.nodes.size(); i++) {
			if (this.nodes.get(i).equals(node))
				return true;
		}
		return false;
	}

	/**
	 * Displays all nodes in the graph.
	 * 
	 * @author Maxence ABRILE
	 * @since 2025-03-22
	 */
	public void display() {
		System.out.println("---------- Graph nodes ----------");
		for (int i = 0; i < this.nodes.size(); i++) {
			System.out.println(this.nodes.get(i).toString());
		}
	}
}
