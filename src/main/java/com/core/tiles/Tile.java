package com.core.tiles;

import com.core.graph.QuadLineGarageNode;
import com.core.graph.QuadLineGraph;
import com.core.graph.QuadLineNode;
import com.core.graph.QuadLineTeleportationNode;
import com.util.Observable;
import com.util.Observer;
import com.util.Verbose;

import com.view.ui.ImageLoader;

import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;

public class Tile implements Observable, Verbose, Cloneable {
	public enum Direction {
		UP("UP"), DOWN("DOWN"), LEFT("LEFT"), RIGHT("RIGHT");

		// 3 4 5 6
		private String value;

		Direction(String value) {
			this.value = value;
		}

		public String getValue() {
			return value;
		}

		public static Direction fromInt(String value) {
			for (Direction dir : Direction.values()) {
				if (dir.getValue().equals(value)) {
					return dir;
				}
			}
			throw new IllegalArgumentException("Valeur de direction inconnue : " + value);
		}

	}

	public enum DirectionType {
		DIRECT("DIRECT"), INDIRECT("INDIRECT");

		// 0 1
		public String value;

		DirectionType(String value) {
			this.value = value;
		}

		public String getValue() {
			return value;
		}

		public static DirectionType fromInt(String value) {
			for (DirectionType dir : DirectionType.values()) {
				if (dir.getValue().equals(value)) {
					return dir;
				}
			}
			throw new IllegalArgumentException("Valeur de DirectionType inconnue : " + value);
		}

	}

	protected final int[] pos;
	protected final int sides;

	protected ArrayList<QuadLineNode> nodes; // UP, LEFT, DOWN, RIGHT
	private final List<Observer> observers = new ArrayList<>();
	protected String type = "INERT";

	public Tile(int i, int j, int sides) {
		this.pos = new int[] { i, j }; // Set tile position

		this.nodes = new ArrayList<QuadLineNode>();

		this.sides = sides;
	}

	// Getters
	public String getType() {
		return this.type;
	}

	public int[] getPos() {
		return this.pos;
	}

	public int getIPos() {
		return this.pos[0];
	}

	public int getJPos() {
		return this.pos[1];
	}

	public ArrayList<QuadLineNode> getNodes() {
		return this.nodes;
	}

	public ImageIcon getIcon() {
		return ImageLoader.getImage(getType());
	}

	public void setType(String t) {
		this.type = t;
	}

	/**
	 * Creates a new instance of a Segment array to avoid modyfing the
	 * real Segment[] array without permission.
	 * 
	 * @return Segment[this.nodes]
	 */
	public QuadLineNode[] getEdges() {
		final QuadLineNode[] nodes = new QuadLineNode[this.sides];

		for (int i = 0; i < this.nodes.size(); i++) {
			nodes[i] = this.nodes.get(i);
		}

		return nodes;
	}

	public QuadLineNode getEdge(int i) {
		return this.nodes.get(i);
	}

	// Setters
	public void addEdge(QuadLineNode node) {
		this.nodes.add(node);
	}

	public void addEdges(QuadLineNode... nodes) {
		for (int i = 0; i < nodes.length; i++) {
			this.nodes.add(nodes[i]);
		}
	}

	public void setEdge(int i, QuadLineNode node) {
		this.nodes.set(i, node);
	}

	public void replaceNode(QuadLineNode newNode) {
		if (newNode == null)
			return;

		for (int i = 0; i < this.nodes.size(); i++) {
			if (this.nodes.get(i).equals(newNode)) {
				this.nodes.set(i, newNode);
			}
		}
	}

	// Tile logic
	public void bind(QuadLineGraph g) {
		/*
		 * Tile class does absolutly nothing here
		 * because it doesn't bind
		 * with any other tile...
		 */
	}

	public void execute(QuadLineGraph g) {
		/*
		 * Direct and indirect here respectivly refer to:
		 * - for rotation tiles: Clockwise (CW) and Anticlockwise (ACW)
		 * - for translation tiles: The same direction or the opposite
		 */
	}

	// Displaying methods
	public void display() {
		// this.log("---------- Tile nodes ----------");

		for (int i = 0; i < this.nodes.size(); i++) {

			if (this.nodes.get(i) instanceof QuadLineGarageNode) {
				System.out.println(
						((QuadLineGarageNode) this.nodes.get(i)).toString());
				continue;
			}
			if (this.nodes.get(i) instanceof QuadLineTeleportationNode) {
				System.out.println(
						((QuadLineTeleportationNode) this.nodes.get(i)).toString());
				continue;
			}

			System.out.println(this.nodes.get(i).toString());
		}
	}

	public List<int[]> getNodeOffsets() {
		List<int[]> offsets = new ArrayList<>();
		offsets.add(new int[] { -1, 0 }); // left
		offsets.add(new int[] { 0, -1 }); // up
		offsets.add(new int[] { 1, 0 }); // right
		offsets.add(new int[] { 0, 1 }); // down
		return offsets;
	}

	@Override
	public List<Observer> getObservers() {
		return observers;
	}

	@Override
	public Tile clone() {
		try {
			return (Tile) super.clone();
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
			return null;
		}
	}

	public void copyFrom(Tile other) {
	}

}
