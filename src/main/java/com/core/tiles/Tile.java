package com.core.tiles;

import com.util.Observable;

import com.core.segments.Segment;

import com.util.graph.GraphLabel;
import com.core.graph.*;

import com.view.ui.ImageLoader;

import java.util.ArrayList;
import javax.swing.ImageIcon;

public class Tile implements Observable {
	public enum Direction {
		UP, DOWN, LEFT, RIGHT
	}

	public enum DirectionType {
		DIRECT, INDIRECT
	}

	protected final int[] pos;
	protected final int sides;

	protected ArrayList<QuadLineNode> nodes; //  UP, LEFT, DOWN, RIGHT

	public Tile(int i, int j, int sides) {
		this.pos = new int[]{i, j}; // Set tile position

		this.nodes = new ArrayList<QuadLineNode>();

		this.sides = sides;
	}

	// Getters
	public String getType() { return "INERT"; } // Because this tile is inert

	public int[] getPos() { return this.pos; }
	public int getIPos() { return this.pos[0]; }
	public int getJPos() { return this.pos[1]; }
	public ArrayList<QuadLineNode> getNodes() { return this.nodes; }

	public ImageIcon getIcon() {
        return ImageLoader.getImage(getType());
    }

	/** Creates a new instance of a Segment array to avoid modyfing the
	 * real Segment[] array without permission.
	 * 
	 * @return Segment[this.nodes]
	*/
	public QuadLineNode[] getEdges() {
		@SuppressWarnings("unchecked") // Unchecked type casting
		final QuadLineNode[] nodes = new QuadLineNode[this.sides];

		for (int i = 0; i < this.sides; i++) {
			nodes[i] = this.nodes.get(i);
		}
		
		return nodes;
	}

	public QuadLineNode getEdge(int i) { return this.nodes.get(i); }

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

	// Tile logic
	public void bind(QuadLineGraph g) {
		/* Tile class does absolutly nothing here
		 * because it doesn't bind
		 * with any other tile...
		*/
	}

	public void execute(QuadLineGraph g) {
		/* Direct and indirect here respectivly refer to:
		 * - for rotation tiles: Clockwise (CW) and Anticlockwise (ACW)
		 * - for translation tiles: The same direction or the opposite
		*/
	}

	// Displaying methods
	public void display() {
		System.out.println("---------- Tile nodes ----------");
		for (int i = 0; i < this.nodes.size(); i++) {

			if (this.nodes.get(i) instanceof QuadLineGarageNode) {
				System.out.println(
					((QuadLineGarageNode) this.nodes.get(i)).toString()
				);
				continue;
			}
			if (this.nodes.get(i) instanceof QuadLineTeleportationNode) {
				System.out.println(
					((QuadLineTeleportationNode) this.nodes.get(i)).toString()
				);
				continue;
			}

			System.out.println(this.nodes.get(i).toString());
		}
	}
}
