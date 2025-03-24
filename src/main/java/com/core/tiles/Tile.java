package com.core.tiles;

import com.util.Observable;
import com.util.Observer;
import com.util.Verbose;

import com.core.graph.*;
import com.model.UndoRedoModel;
import com.view.ui.ImageLoader;

import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;

public class Tile implements Observable, Verbose {
	public enum Direction {
		UP(3), DOWN(4), LEFT(5), RIGHT(6);

		private int value;

		Direction(int value) {
			this.value = value;
		}

		public int getValue() {
			return value;
		}

		public static Direction fromInt(int value) {
			for (Direction dir : Direction.values()) {
				if (dir.getValue() == value) {
					return dir;
				}
			}
			throw new IllegalArgumentException("Valeur de direction inconnue : " + value);
		}

	}

	public enum DirectionType {
		DIRECT(1), INDIRECT(2);

		public int value;

		DirectionType(int value) {
			this.value = value;
		}

		public int getValue() {
			return value;
		}

		public static DirectionType fromInt(int value) {
			for (DirectionType dir : DirectionType.values()) {
				if (dir.getValue() == value) {
					return dir;
				}
			}
			throw new IllegalArgumentException("Valeur de DirectionType inconnue : " + value);
		}

	}

	protected final int[] pos;
	protected final int sides;

	protected ArrayList<Node> nodes; // UP, LEFT, DOWN, RIGHT
	private final List<Observer> observers = new ArrayList<>();

	public Tile(int i, int j, int sides) {
		this.pos = new int[] { i, j }; // Set tile position

		this.nodes = new ArrayList<Node>();

		this.sides = sides;
	}

	// Getters
	public String getType() {
		return "INERT";
	} // Because this tile is inert

	public int[] getPos() {
		return this.pos;
	}

	public int getIPos() {
		return this.pos[0];
	}

	public int getJPos() {
		return this.pos[1];
	}

	public ImageIcon getIcon() {
		return ImageLoader.getImage(getType());
	}

	/**
	 * Creates a new instance of a Segment array to avoid modyfing the
	 * real Segment[] array without permission.
	 * 
	 * @return Segment[this.nodes]
	 */
	public Node[] getEdges() {
		final Node[] nodes = new Node[this.sides];

		for (int i = 0; i < this.sides; i++) {
			nodes[i] = this.nodes.get(i);
		}

		return nodes;
	}

	public Node getEdge(int i) {
		return this.nodes.get(i);
	}

	// Setters
	public void addEdge(Node node) {
		this.nodes.add(node);
	}

	public void addEdges(Node... nodes) {
		for (int i = 0; i < nodes.length; i++) {
			this.nodes.add(nodes[i]);
		}
	}

	// Tile logic
	public void bind(Graph g) {
		/*
		 * Tile class does absolutly nothing here
		 * because it doesn't bind
		 * with any other tile...
		 */
	}

	public void execute(Graph g, UndoRedoModel undoRedo) {
		/* Direct and indirect here respectivly refer to:
		 * - for rotation tiles: Clockwise (CW) and Anticlockwise (ACW)
		 * - for translation tiles: The same direction or the opposite
		 */
	}

	// Displaying methods
	public void display() {
		this.log("---------- Tile nodes ----------");

		for (int i = 0; i < this.nodes.size(); i++) {
			this.log(this.nodes.get(i).toString());
		}
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}
}
