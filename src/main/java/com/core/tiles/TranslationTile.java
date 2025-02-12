package com.core.tiles;

import com.core.graph.*;

public class TranslationTile extends Tile {
	private final Tile.Direction direction;
	private Tile.DirectionType directionType = null;

	public TranslationTile(int i, int j, int sides, Tile.Direction dir) {
		super(i, j, sides);

		this.direction = dir;
	}

	// Getters
	public Tile.Direction getDirection() {
		return this.direction;
	}

	@Override
	public void bind(Graph g) {
		final int i = this.pos[0] * 2;
		final int j = this.pos[1] * 2;

		int vOffset = 0;
		int hOffset = 0;
		Node node = null;
		

		if (this.direction == Tile.Direction.UP) {
			vOffset = 2;
			node = this.nodes.get(2);
			 System.out.println(node.getIPos() + " " + node.getJPos() + " UP Problem");
			// System.out.println("");
		}
		if (this.direction == Tile.Direction.DOWN) {
			vOffset = -2;
			node = this.nodes.get(0);
			// System.out.println(node.getIPos() + " " + node.getJPos() + " DOWN");
			// System.out.println("");
		}
		if (this.direction == Tile.Direction.RIGHT) {
			hOffset = -2;
			node = this.nodes.get(1);
			// System.out.println(node.getIPos() + " " + node.getJPos() + " RIGHT");
			// System.out.println("");
		}
		if (this.direction == Tile.Direction.LEFT) {
			hOffset = 2;
			node = this.nodes.get(3);
			System.out.println(node.getIPos() + " " + node.getJPos() + " LEFT Problem");
			// System.out.println("");
		}
		System.out.println("Initial node for " + this.direction + ": " + node.getIPos() + " " + node.getJPos());

		Node nextNode;

		// Get the farthest node
		while ((nextNode = g.getNodeByCoords(node.getIPos() + vOffset, node.getJPos() + hOffset))!= null) {
			System.out.println("Checking next: " + nextNode.getIPos() + " " + nextNode.getJPos());
			// System.out.println("--------------------");
			// System.out.println(node.getIPos() + " " + node.getJPos());
			// System.out.println(nextNode.getIPos() + " " + nextNode.getJPos());
			// System.out.println("--------------------");
			node = nextNode;
		}
		System.out.println("Final LAST node: " + node.getIPos() + " " + node.getJPos());


		Node first = node;

		//System.out.println("LAST : " + last.getIPos() + " " + last.getJPos());


		while ((nextNode = g.getNodeByCoords(node.getIPos() - vOffset, node.getJPos() - hOffset)) != null) {
			System.out.println("Binding: " + node.getIPos() + "," + node.getJPos() + " <-> " + nextNode.getIPos() + "," + nextNode.getJPos());
			// System.out.println("--------------------");
			// System.out.println(node.getIPos() + " " + node.getJPos());
			// System.out.println(nextNode.getIPos() + " " + nextNode.getJPos());
			// System.out.println("--------------------");
		
			g.bindNodes(node, i + "_" + j + "-atr", nextNode); 

			g.bindNodes(nextNode, i + "_" + j + "-tr", node);
		
			node = nextNode;
		}

		Node last = node;

		System.out.println("FIRST : " + first.getIPos() + " " + first.getJPos());
		System.out.println("LAST : " + node.getIPos() + " " + node.getJPos());

		//Case to bind the nodes and the last
		g.bindNodes(last
		, i + "_" + j + "-atr"
		, first);

		g.bindNodes(last
		, i + "_" + j + "-tr"
		, first);

		/*
		 * The method has to correspond with the
		 * translation movement.
		 */
	}

	@Override
	public void execute(Graph g) {

	}
}
